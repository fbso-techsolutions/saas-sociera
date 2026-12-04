# ⚙️ TASK-0010 — Migração via Flyway CLI e papéis de banco

| Campo | Valor |
|---|---|
| **Origem** | [FEATURE-0002.0004 §8](../../prj-produto/features/FEATURE-0002.0004-segregacao-multi-tenant.md) · [ADR-007](../../../../docs/tecnico/arquitetura/adrs/adr-007-papeis-banco-migracao.md) |
| **Projeto** | Sociera by FBSO · PRJ-CORP-2026-0000-CRM |
| **Sprint** | Pós-Sprint 1 (dívida técnica) |
| **Dono** | Thiago Daniel (backend) · apoio Lourival Louro (infra) |
| **Esforço** | 6h |
| **Depende de** | [TASK-0008](TASK-0008-rls.md) |

## 1. Objetivo

Separar a credencial de runtime da credencial de migração e tirar o Flyway embarcado do serviço:
runtime sempre como `sociera_app` (sem DDL, sujeito à RLS) e migrations sempre via Flyway CLI como
`sociera_migrator`.

## 2. O que implementar/entregar

- Papéis `sociera_app` e `sociera_migrator` provisionados por IaC/init (sem senha em migration).
- Serviço `flyway` no `docker-compose` (dev) e steps de CLI no CI (PR valida no efêmero; push
  migra o ambiente via GitHub Environments).
- Quarkus: datasource `sociera_app`, `migrate-at-start=false`, `validate-at-start=true`.
- `V4__runtime_grants.sql`: grants + `ALTER DEFAULT PRIVILEGES` por schema (tabelas e sequences).
- Wiring do `TenantSessionEnabler` via `@TenantAware` (dentro da transação) e `OutboxWriter`.
- Testes provando `current_user = sociera_app`, `usesuper=false`, `usebypassrls=false`, INSERT
  negado sem `app.current_tenant` e escrita permitida com `@TenantAware`.

## 3. Critério de saída

- [x] Nenhum serviço/ambiente usa credencial de migração; migrations não rodam no boot do app.
- [x] `sociera_app` não tem DDL e a RLS é aplicada de fato.
- [x] Flyway CLI aplica e valida as migrations em dev e no CI (PR).
- [x] Workflow de push (`develop`/`release/*`/`main`) estruturado com `environment` e secrets.

## 4. Execução (log)

| Data | Ação/Comando | Resultado esperado | Resultado obtido |
|---|---|---|---|
| 2026-12-04 | `infra/postgres/init/02-roles.sh` (papéis via env, `format(%I/%L)`) + `.env.example` | papéis sem senha hardcoded | ✅ `sociera_app` NOSUPERUSER/NOBYPASSRLS · `sociera_migrator` BYPASSRLS |
| 2026-12-04 | `docker-compose.yml`: serviço `flyway/flyway:13.12.2` + `FLYWAY_*` via env | dev migra via CLI | ✅ `migrate` + `info` OK |
| 2026-12-04 | V3 sem `CREATE ROLE`/senha; `V4__runtime_grants.sql` | grants + default privileges | ✅ 4 migrations aplicadas |
| 2026-12-04 | `application.properties`: `sociera_app`, `migrate-at-start=false`, `validate-at-start=true` | app não migra e valida | ✅ app sobe como `sociera_app` e valida 4 migrations |
| 2026-12-04 | `@TenantAware` + `TenantSessionInterceptor` + `OutboxWriter` | `SET LOCAL` dentro da transação | ✅ `TenantSessionEnablerTest` PASSED |
| 2026-12-04 | `call-ci-backend-sociera.yml`: papéis + `flyway migrate/validate` antes do `verify` | PR valida no efêmero | ✅ workflow atualizado |
| 2026-12-04 | `migrate-sociera.yml`: push develop/release/main com `environment` + guard de secrets | CD de banco estruturado | ✅ workflow criado |

**Decisões/desvios:** `sociera_migrator` tem `BYPASSRLS` para data migrations e seed de testes;
o `sociera_app` continua `NOBYPASSRLS`. As migrations permanecem no classpath apenas para o
`validate-at-start` (checksums) — o serviço não executa `migrate`. Volume de dev anterior exige
`docker compose down -v` uma vez (V3 mudou o checksum).

## 5. Runbook

### 5.1 Validar

```bash
# na raiz do repo
docker compose -f infra/docker-compose.yml up -d --wait postgres keycloak
docker compose -f infra/docker-compose.yml run --rm flyway
docker compose -f infra/docker-compose.yml run --rm flyway info

cd backend
./mvnw -B -pl app -am test
```

Conferir manualmente:

```bash
docker exec -e PGPASSWORD=sociera_app sociera-postgres \
  psql -U sociera_app -d sociera -c \
  "SELECT current_user, usesuper, usebypassrls FROM pg_user WHERE usename = current_user;"
# esperado: sociera_app | f | f

docker exec -e PGPASSWORD=sociera_app sociera-postgres \
  psql -U sociera_app -d sociera -c "CREATE TABLE common.x(id int);"
# esperado: ERROR: permission denied for schema common
```

### 5.2 Parar / resetar

```bash
docker compose -f infra/docker-compose.yml down       # preserva o volume
docker compose -f infra/docker-compose.yml down -v    # reset total (reaplica init + migrations)
```
