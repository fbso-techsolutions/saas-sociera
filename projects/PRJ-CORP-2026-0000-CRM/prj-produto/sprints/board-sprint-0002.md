# 🗂️ Board — Sprint 2 (RBAC, Parties e Leads) · período a confirmar

> **O que é:** camada fina de status da Sprint 2 — 4 stories comprometidas + 1 stretch. Camada grossa: [backlog](../../../../docs/produto/backlog/BACKLOG-LIST.md). Etapas: `⬜ A fazer` → `🔄 Em execução` → `🔎 Em review` → `🧪 Em testes` → `✅ Entregue`.

| Campo | Valor |
|---|---|
| **Sprint** | Período a confirmar (sugestão 04/01–15/01/2027) |
| **Escopo** | 4 stories + 1 stretch |
| **WIP `Em execução`** | 0 / limite |
| **Atualizado** | 04/12/2026 (rascunho) |

## Itens

| Check | Item | Estado | Dono | Depende de | Tasks | Próxima ação | Evidência |
|---|---|---|---|---|---|---|---|
| 💡 | [US-0005 — RBAC por recurso/ação](../user-stories/US-FEAT-0002.0003-0005-rbac-recursos.md) | `⬜ A fazer` | Thiago Daniel · Romeu Augusto | US-0002 ✅ | [TASK-0011](../../prj-tecnico/tasks/TASK-0011-rbac-keycloak.md) · [TASK-0012](../../prj-tecnico/tasks/TASK-0012-rbac-autorizacao.md) | matriz aprovada ✅ — implementar | — |
| 💡 | [US-0006 — Cadastro de Parties](../user-stories/US-FEAT-0003.0001-0006-cadastro-parties.md) | `⬜ A fazer` | Thiago Daniel · Patricia Varra | US-0004 ✅ · US-0005 | [TASK-0013](../../prj-tecnico/tasks/TASK-0013-parties-modelo-rls.md) · [TASK-0014](../../prj-tecnico/tasks/TASK-0014-parties-crud.md) | unicidade fiscal aprovada ✅ — implementar | — |
| 💡 | [US-0007 — Contrato de ingestão](../user-stories/US-FEAT-0009.0001-0007-contrato-ingestao-leads.md) | `⬜ A fazer` | Thiago Daniel · Marcela Bianco | US-0002 ✅ | [TASK-0015](../../prj-tecnico/tasks/TASK-0015-contrato-ingestao-leads.md) | schema 1.0.0 aprovado ✅ — validar com o portal | — |
| 💡 | [US-0008 — Endpoint de ingestão](../user-stories/US-FEAT-0009.0002-0008-endpoint-ingestao-lead.md) | `⬜ A fazer` | Thiago Daniel · Patricia Varra | US-0006 · US-0007 | [TASK-0016](../../prj-tecnico/tasks/TASK-0016-leads-modelo-dedup.md) · [TASK-0017](../../prj-tecnico/tasks/TASK-0017-leads-endpoint-idempotencia.md) | idempotência/dedup aprovadas ✅ — aguardar Parties + contrato | — |
| 💡 | [US-0009 — Mapeamento de origem](../user-stories/US-FEAT-0009.0003-0009-mapeamento-campos-origem.md) *(stretch)* | `⬜ A fazer` | Thiago Daniel · Marcela Bianco | US-0008 | [TASK-0018](../../prj-tecnico/tasks/TASK-0018-leads-mapeamento-origem.md) | origem aprovada ✅ — avaliar capacidade | — |

**Resumo:** `✅ Entregue` 0 · `🔄 Em execução` 0 · `⬜ A fazer` 5 · bloqueados 0 (decisões de produto fechadas; DoR aguarda validação do PO).

**Compromisso da sprint:** 24 SP (stories) + 3 SP stretch.

## Tasks (saída do Planning)

| Check | Task | Origem | Status | Esforço (h) | Dono |
|---|---|---|---|---|---|
| ⬜ | [TASK-0011 — RBAC Keycloak](../../prj-tecnico/tasks/TASK-0011-rbac-keycloak.md) | [US-0005](../user-stories/US-FEAT-0002.0003-0005-rbac-recursos.md) | `⬜ A fazer` | 6 | Romeu Augusto |
| ⬜ | [TASK-0012 — RBAC autorização](../../prj-tecnico/tasks/TASK-0012-rbac-autorizacao.md) | [US-0005](../user-stories/US-FEAT-0002.0003-0005-rbac-recursos.md) | `⬜ A fazer` | 8 | Thiago Daniel |
| ⬜ | [TASK-0013 — Parties modelo/RLS](../../prj-tecnico/tasks/TASK-0013-parties-modelo-rls.md) | [US-0006](../user-stories/US-FEAT-0003.0001-0006-cadastro-parties.md) | `⬜ A fazer` | 8 | Thiago Daniel |
| ⬜ | [TASK-0014 — Parties CRUD](../../prj-tecnico/tasks/TASK-0014-parties-crud.md) | [US-0006](../user-stories/US-FEAT-0003.0001-0006-cadastro-parties.md) | `⬜ A fazer` | 8 | Thiago Daniel |
| ⬜ | [TASK-0015 — Contrato de leads](../../prj-tecnico/tasks/TASK-0015-contrato-ingestao-leads.md) | [US-0007](../user-stories/US-FEAT-0009.0001-0007-contrato-ingestao-leads.md) | `⬜ A fazer` | 6 | Thiago Daniel |
| ⬜ | [TASK-0016 — Leads modelo/dedup](../../prj-tecnico/tasks/TASK-0016-leads-modelo-dedup.md) | [US-0008](../user-stories/US-FEAT-0009.0002-0008-endpoint-ingestao-lead.md) | `⬜ A fazer` | 8 | Thiago Daniel |
| ⬜ | [TASK-0017 — Leads endpoint/idempotência](../../prj-tecnico/tasks/TASK-0017-leads-endpoint-idempotencia.md) | [US-0008](../user-stories/US-FEAT-0009.0002-0008-endpoint-ingestao-lead.md) | `⬜ A fazer` | 10 | Thiago Daniel |
| ⬜ | [TASK-0018 — Leads mapeamento/origem](../../prj-tecnico/tasks/TASK-0018-leads-mapeamento-origem.md) | [US-0009](../user-stories/US-FEAT-0009.0003-0009-mapeamento-campos-origem.md) | `⬜ A fazer` (stretch) | 6 | Thiago Daniel |

**Total de esforço:** 60h (54h comprometidas + 6h stretch).

## Capacidade

| Recurso | Papel | Horas comprometidas | Disponibilidade | Saldo |
|---|---|---|---|---|
| Thiago Daniel | Dev backend | 48 | 80 | +32 |
| Romeu Augusto | Tech Lead | 6 | 80 | +74 |
| Lourival Louro | Infra | — | 20 | +20 |
| Patricia Varra | QA | — | 20 | +20 |
