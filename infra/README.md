# 🐳 Infra — ambiente local (docker-compose)

> PostgreSQL 17 + Keycloak auto-hospedado. MVP em Docker Compose; alvo SaaS = K8s + ArgoCD + Helm.

## Serviços

| Serviço | Imagem | Porta (host) | Credenciais |
|---|---|---|---|
| postgres | `postgres:17-alpine` | 5432 | db `sociera` (app) + db `keycloak` (Keycloak) · superuser `sociera` · senha `sociera` |
| keycloak | `quay.io/keycloak/keycloak:26.1` | 8180 (→ 8080) | admin `admin`/`admin` · realm `sociera` |
| flyway | `flyway/flyway:13.12.2` | — (one-shot) | `sociera_migrator` (só migração) |

**Papéis de banco (ADR-007):**

- `sociera_migrator` — dono dos schemas/tabelas, `BYPASSRLS`; usado **somente** pelo Flyway CLI.
- `sociera_app` — runtime, `NOSUPERUSER`/`NOBYPASSRLS`, sem DDL; sujeito à RLS.

## Fluxo

```bash
docker compose up -d --wait postgres keycloak  # sobe a infra (healthcheck verde)
docker compose run --rm flyway                 # aplica as migrations (Flyway CLI)
docker compose run --rm flyway info            # status do histórico
docker compose ps                              # status + health de cada serviço
docker compose down                            # para (preserva o volume pgdata)
docker compose down -v                         # reset total (apaga o volume — recria do zero)
```

> ⚠️ `flyway` é **one-shot**: `up -d --wait` sem listar os serviços falha quando o container
> sai com 0. Use `up -d --wait postgres keycloak` e rode o Flyway via `run --rm flyway`.

- Keycloak admin console: <http://localhost:8180> (realm `sociera` importado de `keycloak/realm-export.json`).
- PostgreSQL: `jdbc:postgresql://localhost:5432/sociera`.

## Backend

O backend conecta via `jdbc:postgresql://localhost:5432/sociera` como **`sociera_app`** e **não
migra** (`quarkus.flyway.migrate-at-start=false`). O schema (7 schemas + `common.outbox_events`)
é criado pelo **Flyway CLI** (`docker compose run --rm flyway`), usando `sociera_migrator`.
`validate-at-start=true` só confere o histórico (leitura).

> 🔁 **Volume antigo:** como V3 deixou de criar o papel `sociera_app` (ADR-007), um volume de dev
> anterior precisa de `docker compose down -v` uma vez. O init `02-roles.sh` provisiona os papéis
> no primeiro boot.

## CI/CD — migração (ADR-007)

- **PR → `develop`:** `call-ci-backend-sociera.yml` sobe um Postgres efêmero, cria os papéis,
  roda `flyway migrate` + `validate` e só então `./mvnw verify`.
- **push em `develop` / `release/*` / `main`:** `migrate-sociera.yml` aplica no banco real do
  GitHub Environment (`development` / `staging` / `production`), com os secrets:
  `DB_URL`, `DB_MIGRATOR_USER`, `DB_MIGRATOR_PASSWORD`. Enquanto `DB_URL` não existir, o step
  apenas registra um notice e pula a migração.

## Keycloak (realm versionado)

`keycloak/realm-export.json` é a **fonte de verdade** do realm (config como código — TASK-0004):

- **Realm:** `sociera`.
- **Client:** `sociera-web` — SPA pública, authorization code + PKCE, redirect `http://localhost:5173/*`.
- **Claim:** `tenant_id` (UUID) injetada no token via mapper de atributo de usuário (scope `tenant`) — base do isolamento multi-tenant (BR-0002 · ADR-002).

**Issuer / discovery:**
```bash
curl http://localhost:8180/realms/sociera/.well-known/openid-configuration
```

> ⚠️ O realm é importado **somente no primeiro boot** (banco vazio). Após mudar o `realm-export.json`,
> rode `docker compose down -v && docker compose up -d` para reaplicar.

## Observações

- **Versão do Keycloak:** `26.1` (ajuste se precisar de outra).
- **Healthcheck do Keycloak:** checa a porta de gestão `9000` (`KC_HEALTH_ENABLED=true` +
  `/health/ready`). Se o container não reportar `healthy`, confirme que a imagem tem `/bin/bash`
  (para o `/dev/tcp`) ou troque por um check HTTP com `curl`/`wget`.
