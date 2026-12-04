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

**Decisões/desvios:** o superuser `sociera` (POSTGRES_USER) **contorna a RLS** — criado o papel **`sociera_app`** (não-superuser) para o runtime. A troca do datasource da app (`sociera` → `sociera_app`) fica pendente da decisão "papel de banco" (FEATURE-0002.0004 §8). Variável `app.current_tenant` (task/guardrail); a ADR-005 cita `app.current_tenant_id` — inconsistência a alinhar.

## 5. Runbook

### 5.1 Validar (reproduzir a validação)

Pré-requisitos: PostgreSQL no ar (`docker compose up -d`).

```bash
cd backend
./mvnw -B -pl app -am test -Dtest=TenantRlsTest -Dsurefire.failIfNoSpecifiedTests=false
```

Manual (psql): como `sociera_app`, `SET LOCAL app.current_tenant = '<uuid>'` → só o tenant; sem `SET LOCAL` → 0 linhas (fail-closed).
