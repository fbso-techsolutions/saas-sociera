# 🗺️ Roteiro de Execução — Sprint 2

> Ordem cronológica sugerida das tasks, respeitando as dependências do [board](board-sprint-0002.md).
> **Período a confirmar** — as janelas abaixo são relativas, não datas fechadas.

| # | Task | Depende de | Dono | Janela (relativa) |
|---|---|---|---|---|
| 1 | [TASK-0011 — RBAC Keycloak](../../prj-tecnico/tasks/TASK-0011-rbac-keycloak.md) | — | Romeu Augusto | dia 1–2 |
| 2 | [TASK-0012 — RBAC autorização](../../prj-tecnico/tasks/TASK-0012-rbac-autorizacao.md) | [TASK-0011](../../prj-tecnico/tasks/TASK-0011-rbac-keycloak.md) | Thiago Daniel | dia 2–4 |
| 3 | [TASK-0013 — Parties modelo/RLS](../../prj-tecnico/tasks/TASK-0013-parties-modelo-rls.md) | [TASK-0008](../../prj-tecnico/tasks/TASK-0008-rls.md) ✅ · [TASK-0010](../../prj-tecnico/tasks/TASK-0010-migracao-flyway-papeis.md) ✅ | Thiago Daniel | dia 1–3 |
| 4 | [TASK-0014 — Parties CRUD](../../prj-tecnico/tasks/TASK-0014-parties-crud.md) | [TASK-0013](../../prj-tecnico/tasks/TASK-0013-parties-modelo-rls.md) · [TASK-0012](../../prj-tecnico/tasks/TASK-0012-rbac-autorizacao.md) | Thiago Daniel | dia 3–5 |
| 5 | [TASK-0015 — Contrato de leads](../../prj-tecnico/tasks/TASK-0015-contrato-ingestao-leads.md) | — (paralelo) | Thiago Daniel · Marcela Bianco | dia 1–4 |
| 6 | [TASK-0016 — Leads modelo/dedup](../../prj-tecnico/tasks/TASK-0016-leads-modelo-dedup.md) | [TASK-0013](../../prj-tecnico/tasks/TASK-0013-parties-modelo-rls.md) · [TASK-0015](../../prj-tecnico/tasks/TASK-0015-contrato-ingestao-leads.md) | Thiago Daniel | dia 4–6 |
| 7 | [TASK-0017 — Leads endpoint/idempotência](../../prj-tecnico/tasks/TASK-0017-leads-endpoint-idempotencia.md) | [TASK-0016](../../prj-tecnico/tasks/TASK-0016-leads-modelo-dedup.md) | Thiago Daniel | dia 5–8 |
| 8 | [TASK-0018 — Leads mapeamento/origem](../../prj-tecnico/tasks/TASK-0018-leads-mapeamento-origem.md) *(stretch)* | [TASK-0017](../../prj-tecnico/tasks/TASK-0017-leads-endpoint-idempotencia.md) | Thiago Daniel · Marcela Bianco | dia 8–10 |

> **Paralelização:** TASK-0011 ∥ TASK-0013 ∥ TASK-0015. **Caminho crítico:** 0013 → 0014 →
> 0016 → 0017. O stretch (0018) só entra se o caminho crítico estiver sob controle.
>
> **Review:** fim da sprint. **Retro:** após a review. Backend é o caminho crítico (Thiago);
> Felipe (frontend) pode antecipar as stories de UI fora do corte.
