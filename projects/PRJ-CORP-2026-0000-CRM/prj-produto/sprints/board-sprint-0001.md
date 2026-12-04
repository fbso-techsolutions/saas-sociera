# 🗂️ Board — Sprint 1 (Fundação e Multi-tenancy) · 07/12/2026 – 18/12/2026

> **O que é:** camada fina de status da Sprint 1 — 7 itens (3 enablers + 4 stories). Camada grossa: [backlog](../../../../docs/produto/backlog/BACKLOG-LIST.md). Etapas: `⬜ A fazer` → `🔄 Em execução` → `🔎 Em review` → `🧪 Em testes` → `✅ Entregue`.

| Campo | Valor |
|---|---|
| **Sprint** | 07/12 – 18/12/2026 · 10 dias úteis |
| **Escopo** | 4 stories + 3 enablers |
| **WIP `Em execução`** | 0 / limite |
| **Atualizado** | 04/12/2026 (Sprint concluída) |

## Itens

| Check | Item | Estado | Dono | Depende de | Tasks | Próxima ação | Evidência |
|---|---|---|---|---|---|---|---|
| 🏁 | [ENABLER-0001 — Repositório e estrutura](../../prj-tecnico/enablers/ENABLER-0001-repositorio-estrutura.md) | `✅ Entregue` | Romeu Augusto | — | [TASK-0001](../../prj-tecnico/tasks/TASK-0001-estrutura-monorepo.md) | — | `mvnw compile` + `npm typecheck` ✅ |
| 🏁 | [ENABLER-0002 — Ambientes locais](../../prj-tecnico/enablers/ENABLER-0002-ambientes-locais.md) | `✅ Entregue` | Lourival Louro | [ENABLER-0001](../../prj-tecnico/enablers/ENABLER-0001-repositorio-estrutura.md) | [TASK-0002](../../prj-tecnico/tasks/TASK-0002-docker-compose.md) | — | `docker compose ps` ✅ |
| 🏁 | [ENABLER-0003 — CI](../../prj-tecnico/enablers/ENABLER-0003-ci-github-actions.md) | `✅ Entregue` | Romeu Augusto | [ENABLER-0001](../../prj-tecnico/enablers/ENABLER-0001-repositorio-estrutura.md) | [TASK-0003](../../prj-tecnico/tasks/TASK-0003-workflow-ci.md) | — | `ci-fbso` ✅ (PR #1) |
| 🏁 | [US-0002.0001-0001 — Realm Keycloak](../user-stories/US-FEAT-0002.0001-0001-realm-client-keycloak.md) | `✅ Entregue` | Romeu Augusto | [ENABLER-0002](../../prj-tecnico/enablers/ENABLER-0002-ambientes-locais.md) | [TASK-0004](../../prj-tecnico/tasks/TASK-0004-realm-client-keycloak.md) | — | issuer responde ✅ |
| 🏁 | [US-0002.0001-0002 — Auth OIDC](../user-stories/US-FEAT-0002.0001-0002-autenticacao-oidc-backend.md) | `✅ Entregue` | Thiago Daniel | [US-0002.0001-0001](../user-stories/US-FEAT-0002.0001-0001-realm-client-keycloak.md) | [TASK-0005](../../prj-tecnico/tasks/TASK-0005-login-oidc.md) · [TASK-0006](../../prj-tecnico/tasks/TASK-0006-protecao-rotas.md) | — | `200/401` + health ✅ |
| 🏁 | [US-0002.0002-0003 — Tenant context](../user-stories/US-FEAT-0002.0002-0003-tenant-context-filtro.md) | `✅ Entregue` | Thiago Daniel | [US-0002.0001-0002](../user-stories/US-FEAT-0002.0001-0002-autenticacao-oidc-backend.md) | [TASK-0007](../../prj-tecnico/tasks/TASK-0007-filter-tenant.md) | — | cross-tenant filtrado ✅ |
| 🏁 | [US-0002.0004-0004 — RLS + isolamento](../user-stories/US-FEAT-0002.0004-0004-rls-isolamento.md) | `✅ Entregue` | Thiago Daniel | [US-0002.0002-0003](../user-stories/US-FEAT-0002.0002-0003-tenant-context-filtro.md) | [TASK-0008](../../prj-tecnico/tasks/TASK-0008-rls.md) · [TASK-0009](../../prj-tecnico/tasks/TASK-0009-teste-isolamento.md) · [TASK-0010](../../prj-tecnico/tasks/TASK-0010-migracao-flyway-papeis.md) | — | RLS cross-tenant ✅ · papéis/migração (ADR-007) ✅ |

**Resumo:** `✅ Entregue` 7 · `🔄 Em execução` 0 · `⬜ A fazer` 0 · bloqueados 0.

**Compromisso da sprint:** 18 SP (stories) · 8 Job Size (enablers).

## Tasks (saída do Planning)

| Check | Task | Origem | Status | Esforço (h) | Dono |
|---|---|---|---|---|---|
| 🏁 | [TASK-0001 — Estrutura monorepo](../../prj-tecnico/tasks/TASK-0001-estrutura-monorepo.md) | [ENABLER-0001](../../prj-tecnico/enablers/ENABLER-0001-repositorio-estrutura.md) | `✅ Entregue` | 4 | Romeu Augusto |
| 🏁 | [TASK-0002 — docker-compose](../../prj-tecnico/tasks/TASK-0002-docker-compose.md) | [ENABLER-0002](../../prj-tecnico/enablers/ENABLER-0002-ambientes-locais.md) | `✅ Entregue` | 6 | Lourival Louro |
| 🏁 | [TASK-0003 — Workflow CI](../../prj-tecnico/tasks/TASK-0003-workflow-ci.md) | [ENABLER-0003](../../prj-tecnico/enablers/ENABLER-0003-ci-github-actions.md) | `✅ Entregue` | 4 | Romeu Augusto |
| 🏁 | [TASK-0004 — Realm + client](../../prj-tecnico/tasks/TASK-0004-realm-client-keycloak.md) | [US-0002.0001-0001](../user-stories/US-FEAT-0002.0001-0001-realm-client-keycloak.md) | `✅ Entregue` | 6 | Romeu Augusto |
| 🏁 | [TASK-0005 — Login OIDC](../../prj-tecnico/tasks/TASK-0005-login-oidc.md) | [US-0002.0001-0002](../user-stories/US-FEAT-0002.0001-0002-autenticacao-oidc-backend.md) | `✅ Entregue` | 8 | Thiago Daniel |
| 🏁 | [TASK-0006 — Proteção de rotas](../../prj-tecnico/tasks/TASK-0006-protecao-rotas.md) | [US-0002.0001-0002](../user-stories/US-FEAT-0002.0001-0002-autenticacao-oidc-backend.md) | `✅ Entregue` | 4 | Thiago Daniel |
| 🏁 | [TASK-0007 — Filtro tenant](../../prj-tecnico/tasks/TASK-0007-filter-tenant.md) | [US-0002.0002-0003](../user-stories/US-FEAT-0002.0002-0003-tenant-context-filtro.md) | `✅ Entregue` | 8 | Thiago Daniel |
| 🏁 | [TASK-0008 — RLS](../../prj-tecnico/tasks/TASK-0008-rls.md) | [US-0002.0004-0004](../user-stories/US-FEAT-0002.0004-0004-rls-isolamento.md) | `✅ Entregue` | 6 | Thiago Daniel |
| 🏁 | [TASK-0009 — Teste isolamento](../../prj-tecnico/tasks/TASK-0009-teste-isolamento.md) | [US-0002.0004-0004](../user-stories/US-FEAT-0002.0004-0004-rls-isolamento.md) | `✅ Entregue` | 4 | Patricia Varra |
| 🏁 | [TASK-0010 — Migração Flyway + papéis](../../prj-tecnico/tasks/TASK-0010-migracao-flyway-papeis.md) | [FEATURE-0002.0004 §8](../features/FEATURE-0002.0004-segregacao-multi-tenant.md) · [ADR-007](../../../../docs/tecnico/arquitetura/adrs/adr-007-papeis-banco-migracao.md) | `✅ Entregue` (pós-sprint) | 6 | Thiago Daniel |

**Total de esforço:** 50h planejadas + 6h de dívida técnica pós-sprint (TASK-0010) = **56h**.

## Capacidade

| Recurso | Papel | Horas comprometidas | Disponibilidade | Saldo |
|---|---|---|---|---|
| Thiago Daniel | Dev backend | 26 | 80 | +54 |
| Romeu Augusto | Tech Lead | 14 | 80 | +66 |
| Lourival Louro | Infra | 6 | 20 | +14 |
| Patricia Varra | QA | 4 | 20 | +16 |
