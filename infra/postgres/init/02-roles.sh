#!/usr/bin/env bash
# Provisiona os papéis de banco no primeiro boot do volume (ADR-007).
#
# - sociera_migrator: dono dos schemas/tabelas; usado SOMENTE pelo Flyway CLI.
#   BYPASSRLS para data migrations que precisam varrer todos os tenants.
# - sociera_app: runtime; NOSUPERUSER, NOBYPASSRLS, sem DDL.
#
# Segredos vêm do ambiente (`.env` em dev; secret manager/IaC em produção).
# Nenhuma senha ou papel é criado dentro de migration.
set -euo pipefail

: "${POSTGRES_USER:?POSTGRES_USER não definido}"
: "${POSTGRES_DB:?POSTGRES_DB não definido}"
: "${DB_MIGRATOR_USER:?DB_MIGRATOR_USER não definido}"
: "${DB_MIGRATOR_PASSWORD:?DB_MIGRATOR_PASSWORD não definido}"
: "${DB_APP_USER:?DB_APP_USER não definido}"
: "${DB_APP_PASSWORD:?DB_APP_PASSWORD não definido}"

psql_args=(-v ON_ERROR_STOP=1 --username "$POSTGRES_USER" --dbname "$POSTGRES_DB")
# No init do container o psql usa o socket local; no CI usamos PGHOST=localhost.
if [ -n "${PGHOST:-}" ]; then
  psql_args+=(--host "$PGHOST")
fi

# `format(%I/%L)` evita injeção de SQL e cobre nomes/senhas com caracteres especiais.
psql "${psql_args[@]}" \
  -v migrator_user="$DB_MIGRATOR_USER" \
  -v migrator_password="$DB_MIGRATOR_PASSWORD" \
  -v app_user="$DB_APP_USER" \
  -v app_password="$DB_APP_PASSWORD" <<'SQL'
SELECT format(
  'CREATE ROLE %I LOGIN PASSWORD %L NOSUPERUSER NOCREATEDB NOCREATEROLE BYPASSRLS',
  :'migrator_user', :'migrator_password'
)
WHERE NOT EXISTS (SELECT 1 FROM pg_roles WHERE rolname = :'migrator_user')
\gexec

SELECT format(
  'CREATE ROLE %I LOGIN PASSWORD %L NOSUPERUSER NOCREATEDB NOCREATEROLE NOBYPASSRLS',
  :'app_user', :'app_password'
)
WHERE NOT EXISTS (SELECT 1 FROM pg_roles WHERE rolname = :'app_user')
\gexec

-- Idempotência: garante os atributos mesmo se o papel já existia.
SELECT format('ALTER ROLE %I NOSUPERUSER NOCREATEDB NOCREATEROLE BYPASSRLS', :'migrator_user')
\gexec
SELECT format('ALTER ROLE %I NOSUPERUSER NOCREATEDB NOCREATEROLE NOBYPASSRLS', :'app_user')
\gexec

-- O migrator cria schemas e a tabela de histórico do Flyway; o app só conecta.
SELECT format('GRANT CREATE, CONNECT ON DATABASE %I TO %I', current_database(), :'migrator_user')
\gexec
SELECT format('GRANT CONNECT ON DATABASE %I TO %I', current_database(), :'app_user')
\gexec

-- PG 15+: `public` não concede CREATE a PUBLIC; o histórico do Flyway vive nele.
SELECT format('GRANT CREATE, USAGE ON SCHEMA public TO %I', :'migrator_user')
\gexec
SELECT format('GRANT USAGE ON SCHEMA public TO %I', :'app_user')
\gexec

-- O migrator pode assumir o papel de runtime (SET LOCAL ROLE nos testes de RLS).
-- O contrário não acontece: o app nunca herda privilégios de DDL.
SELECT format('GRANT %I TO %I', :'app_user', :'migrator_user')
\gexec
SQL
