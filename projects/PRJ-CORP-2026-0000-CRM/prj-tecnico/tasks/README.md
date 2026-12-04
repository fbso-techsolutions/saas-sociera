# ⚙️ Tasks — índice

> Tasks do projeto (saída do Planning). Formato: [template-task-v1.md](https://github.com/fbso-techsolutions/platform-standards/blob/main/standards/agile/template-task-v1.md).

## Tasks

| ID | Título | Origem | Status |
|---|---|---|---|
| [TASK-0001](TASK-0001-estrutura-monorepo.md) | Estrutura do monorepo | ENABLER-0001 | ✅ Entregue |
| [TASK-0002](TASK-0002-docker-compose.md) | docker-compose | ENABLER-0002 | ✅ Entregue |
| [TASK-0003](TASK-0003-workflow-ci.md) | Workflow CI | ENABLER-0003 | ✅ Entregue |
| [TASK-0004](TASK-0004-realm-client-keycloak.md) | Realm + client Keycloak | US-0002.0001-0001 | ✅ Entregue |
| [TASK-0005](TASK-0005-login-oidc.md) | Login OIDC | US-0002.0001-0002 | ✅ Entregue |
| [TASK-0006](TASK-0006-protecao-rotas.md) | Proteção de rotas | US-0002.0001-0002 | ✅ Entregue |
| [TASK-0007](TASK-0007-filter-tenant.md) | Filtro tenant | US-0002.0002-0003 | ✅ Entregue |
| [TASK-0008](TASK-0008-rls.md) | RLS | US-0002.0004-0004 | ✅ Entregue |
| [TASK-0009](TASK-0009-teste-isolamento.md) | Teste isolamento | US-0002.0004-0004 | ✅ Entregue |
| [TASK-0010](TASK-0010-migracao-flyway-papeis.md) | Migração via Flyway CLI e papéis de banco | FEATURE-0002.0004 §8 · ADR-007 | ✅ Entregue |

## Estrutura do card de task

Cada `TASK-{NNNN}` segue o [template](https://github.com/fbso-techsolutions/platform-standards/blob/main/standards/agile/template-task-v1.md):

- **§1 Objetivo · §2 O que implementar · §3 Critério de saída** — `[Planejamento]` (ao criar a task).
- **§4 Execução (log)** — `[Execução]` — o **histórico** (comando → esperado → obtido) + desvios. **Preencher durante a execução, uma linha por ação.**
- **§5 Runbook** — `[Execução]` — o **"como testar/operar"** passo a passo (`### 5.1 Validar` + `### 5.2 Parar`). **Preencher quando a entrega tiver operação.**
