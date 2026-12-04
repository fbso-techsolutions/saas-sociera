# 🧭 EPIC-0006 — Gestão de Oportunidades (Deals)

| Campo | Valor |
|---|---|
| **Projeto** | Sociera · PRJ-CORP-2026-0000-CRM |
| **Épico** | `EPIC-0006` — Gestão de Oportunidades (Deals) |
| **B-REQs atendidas** | B-REQ-04 |
| **Features** | 3 — `FEATURE-0006.0001` … `FEATURE-0006.0003` |
| **Prioridade** | Onda 1-Must (Fase 1) |
| **Origem** | [PRD](../../PRD.md) · [requisitos de negócio](../../prj-negocio/requisitos/requisitos-negocio.md) · [ADR-003](../../../../docs/tecnico/arquitetura/adrs/adr-003-pipeline-stages-relacional.md) |
| **Status** | 📝 Rascunho (2026-11-26) |

## 1. Objetivo — `[Núcleo]`

- **Problema:** sem registrar oportunidades com etapa, valor e responsável, o funil não é
  operacionalizável no dia a dia.
- **Solução:** CRUD de `Deal` vinculado a Party + Pipeline, com Kanban e valores/moeda.
- **Impacto:** acompanhamento real das oportunidades (propostas de consultoria/engenharia).

## 2. Personas de usuário — `[Enriquecimento]`

| Persona | Descrição | Necessidades neste épico |
|---|---|---|
| Usuário do comercial | Conduz oportunidades | Criar, mover e acompanhar deals |
| Gestor comercial | Acompanha o funil | Visão por etapa, valor e responsável |

## 3. Jornadas de alto nível — `[Enriquecimento]`

**Jornada 1 — Criar uma oportunidade**
1. Selecionar a Party e o pipeline.
2. Informar etapa, valor, moeda e responsável.
3. Deal aparece no Kanban.
> 🏷️ Atende `B-REQ-04`

**Jornada 2 — Avançar a oportunidade**
1. Abrir o deal no Kanban.
2. Mover para a próxima etapa.
3. Histórico registra a transição e o tempo na fase.
> 🏷️ Atende `B-REQ-04`

## 4. Requisitos de negócio — `[Núcleo · opcional não-funcional]`

### Funcionais (alto nível)
- CRUD de Deal vinculado a Party + Pipeline.
- Kanban por etapa.
- Valor, moeda e metadata da oportunidade.

### Não-funcionais / restrições (opcional)
- Histórico de movimentação em `deal_stage_history` (ADR-003).
- Isolamento por tenant em deals e histórico.

## 5. Métricas de sucesso — `[Enriquecimento]`

| KPI | Meta |
|---|---|
| Oportunidades com etapa e responsável | 100% |
| Movimentações registradas no histórico | 100% |
| Valor total do funil | — (medir após operação) |

## 6. Valor de negócio — `[Enriquecimento · insumo do WSJF]`

| Critério | Avaliação | Justificativa |
|---|---|---|
| Valor de negócio | Alto | Operacionaliza o funil comercial |
| Criticidade de tempo | Alto | Fecha o ciclo pipeline → oportunidade |
| Redução de risco / oportunidade | Alto | Torna a previsão de vendas possível |

## 7. Features derivadas — `[Núcleo]`

| Feature | Card | Stories |
|---|---|---|
| `FEATURE-0006.0001` — CRUD de Oportunidades (Deal) | — (sem card) | — |
| `FEATURE-0006.0002` — Kanban de oportunidades | — (sem card) | — |
| `FEATURE-0006.0003` — Valor, moeda e metadata | — (sem card) | — |

## 8. Fora do escopo — `[Núcleo]`

- Previsão/forecast e automação de ganho (evolução — eventos).
- Integração com pagamento (fora do CRM).

## 9. Decisões pendentes deste documento

1. `[ ]` Campos obrigatórios mínimos do Deal (responsável, próxima atividade).
2. ✅ Histórico de movimentação de etapa: `deal_stage_history` (tempo em cada fase) — [ADR-003](../../../../docs/tecnico/arquitetura/adrs/adr-003-pipeline-stages-relacional.md).

---

> 💡 **Rastreabilidade:** este card **aponta** para a [matriz de rastreabilidade](../rastreabilidade.md) — fonte única da cadeia B-REQ → épico → feature → story → sprint → release. Não duplicar a matriz aqui.
>
> 🔁 **Regra viva:** mudou o escopo do épico? Atualize este card + [rastreabilidade.md](../rastreabilidade.md) + [índice de épicos](README.md) + [backlog](../../../../docs/produto/backlog/BACKLOG-LIST.md) no mesmo passo.

**Fim do documento.**
