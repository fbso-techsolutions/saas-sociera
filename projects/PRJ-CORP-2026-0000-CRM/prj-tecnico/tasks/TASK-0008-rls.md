# ⚙️ TASK-0008 — RLS (Row-Level Security)

| Campo | Valor |
|---|---|
| **Origem** | [US-FEAT-0002.0004-0004 — RLS + isolamento](../../prj-produto/user-stories/US-FEAT-0002.0004-0004-rls-isolamento.md) |
| **Projeto** | Sociera by FBSO · PRJ-CORP-2026-0000-CRM |
| **Sprint** | [Sprint 1](../../prj-produto/sprints/sprint-0001-fundacao-multi-tenancy.md) |
| **Dono** | Thiago Daniel |
| **Esforço** | 6h |
| **Depende de** | [TASK-0007](TASK-0007-filter-tenant.md) |

## 1. Objetivo

Aplicar Row-Level Security no PostgreSQL (segunda camada de isolamento).

## 2. O que implementar/entregar

- Migração Flyway com políticas RLS por tenant.
- `SET LOCAL app.current_tenant` na conexão transacional.

## 3. Critério de saída

- [x] Query sem `app.current_tenant` definido é negada (fail-closed).

## 4. Execução (log)

| Data | Ação/Comando | Resultado esperado | Resultado obtido |
|---|---|---|---|
| 2026-12-03 | `V3__rls_tenant_isolation.sql` (ENABLE + FORCE RLS + policy + role `sociera_app` + grants) | RLS ativa, fail-closed | ✅ |
| 2026-12-03 | `TenantSessionEnabler` (`SET LOCAL` via `session.doWork`) | `SET LOCAL` na conexão transacional | ✅ |
| 2026-12-03 | `TenantRlsTest`: sem `app.current_tenant` → 0 linhas; `SET LOCAL` A → só A | fail-closed + cross-tenant | ✅ TEST PASSED |
| 2026-12-04 | Papéis separados (`sociera_app` runtime · `sociera_migrator` Flyway CLI); V3 sem `CREATE ROLE`/senha; `V4__runtime_grants.sql` com grants + default privileges | runtime sem DDL, RLS efetiva, tabelas futuras acessíveis | ✅ ADR-007 |
| 2026-12-04 | Quarkus: datasource `sociera_app`, `migrate-at-start=false`, `validate-at-start=true`; Flyway CLI no compose/CI | serviço não migra e valida o histórico (leitura) | ✅ app sobe e valida 4 migrations |
| 2026-12-04 | `TenantRlsTest` com `current_user`/`usesuper`/`usebypassrls` + INSERT negado; `TenantSessionEnablerTest` (`@TenantAware`) | prova do papel de runtime e do `SET LOCAL` | ✅ 3 testes PASSED |

**Decisões/desvios:** o superuser `sociera` (POSTGRES_USER) **contorna a RLS**; o runtime passou a
usar **`sociera_app`** (`NOSUPERUSER`/`NOBYPASSRLS`, sem DDL) e a migração **`sociera_migrator`**
via **Flyway CLI**. A decisão está na [ADR-007](../../../../docs/tecnico/arquitetura/adrs/adr-007-papeis-banco-migracao.md)
e o desdobramento operacional na [TASK-0010](TASK-0010-migracao-flyway-papeis.md). Variável
alinhada em todo o repo: **`app.current_tenant`**.

## 5. Runbook

### 5.1 Validar (reproduzir a validação)

Pré-requisitos: PostgreSQL no ar e migrations aplicadas pelo CLI (ADR-007).

```bash
# na raiz do repo
docker compose -f infra/docker-compose.yml up -d --wait postgres keycloak
docker compose -f infra/docker-compose.yml run --rm flyway

# testes (datasource de teste = migrator; asserções de RLS = sociera_app)
cd backend
./mvnw -B -pl app -am test -Dtest='TenantRlsTest,TenantSessionEnablerTest' \
  -Dsurefire.failIfNoSpecifiedTests=false
```

Manual (psql): como `sociera_app`, `SET LOCAL app.current_tenant = '<uuid>'` → só o tenant; sem
`SET LOCAL` → 0 linhas (fail-closed). Como `sociera_app`, `CREATE TABLE` deve falhar
(`permission denied for schema`).
