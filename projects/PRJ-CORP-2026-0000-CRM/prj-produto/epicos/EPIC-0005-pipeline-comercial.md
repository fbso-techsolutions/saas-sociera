# 🧭 EPIC-0005 — Pipeline Comercial

| Campo | Valor |
|---|---|
| **Projeto** | Sociera · PRJ-CORP-2026-0000-CRM |
| **Épico** | `EPIC-0005` — Pipeline Comercial |
| **B-REQs atendidas** | B-REQ-04 |
| **Features** | 2 — `FEATURE-0005.0001` · `FEATURE-0005.0002` |
| **Prioridade** | Onda 1-Must (Fase 1) |
| **Origem** | [PRD](../../PRD.md) · [requisitos de negócio](../../prj-negocio/requisitos/requisitos-negocio.md) · [ADR-003](../../../../docs/tecnico/arquitetura/adrs/adr-003-pipeline-stages-relacional.md) |
| **Status** | 📝 Rascunho (2026-11-26) |

## 1. Objetivo — `[Núcleo]`

- **Problema:** o comercial precisa de funis com etapas próprias por tipo de venda (consultoria,
  produtos).
- **Solução:** pipelines configuráveis por tenant, com etapas ordenadas e histórico de transições.
- **Impacto:** processo de vendas padronizado e auditável.

## 2. Personas de usuário — `[Enriquecimento]`

| Persona | Descrição | Necessidades neste épico |
|---|---|---|
| Gestor comercial | Define o processo de vendas | Configurar pipelines e etapas por tipo de venda |
| Usuário do comercial | Move oportunidades no funil | Etapas claras e histórico de movimentação |

## 3. Jornadas de alto nível — `[Enriquecimento]`

**Jornada 1 — Configurar um pipeline**
1. Criar um pipeline do tenant (ex.: consultoria, produtos).
2. Definir etapas ordenadas e marcar ganho/perda.
3. Pipeline fica disponível para os deals.
> 🏷️ Atende `B-REQ-04`

**Jornada 2 — Movimentar um deal**
1. Abrir o deal no pipeline.
2. Mover para a próxima etapa.
3. Sistema registra a transição no histórico.
> 🏷️ Atende `B-REQ-04`

## 4. Requisitos de negócio — `[Núcleo · opcional não-funcional]`

### Funcionais (alto nível)
- Pipelines configuráveis por tenant.
- Etapas ordenadas com marcação de ganho/perda.
- Histórico de transições com tempo em cada etapa.

### Não-funcionais / restrições (opcional)
- Etapas em tabela relacional (ADR-003), não JSONB.
- Isolamento por tenant em pipelines e histórico.

## 5. Métricas de sucesso — `[Enriquecimento]`

| KPI | Meta |
|---|---|
| Pipelines ativos por tenant | — (medir no discovery) |
| Transições registradas no histórico | 100% |
| Tempo médio por etapa | — (medir após operação) |

## 6. Valor de negócio — `[Enriquecimento · insumo do WSJF]`

| Critério | Avaliação | Justificativa |
|---|---|---|
| Valor de negócio | Alto | Estrutura o funil comercial |
| Criticidade de tempo | Alto | Pré-requisito para deals e Kanban |
| Redução de risco / oportunidade | Médio | Padroniza e torna o processo auditável |

## 7. Features derivadas — `[Núcleo]`

| Feature | Card | Stories |
|---|---|---|
| `FEATURE-0005.0001` — Pipelines configuráveis | — (sem card) | — |
| `FEATURE-0005.0002` — Etapas e histórico de transições | — (sem card) | — |

## 8. Fora do escopo — `[Núcleo]`

- Automações de movimentação de etapa (evolução — eventos/Kestra).
- Dashboards/relatórios (evolução).

## 9. Decisões pendentes deste documento

1. ✅ Etapas em **tabela própria** (`pipeline_stages` + `deal_stage_history`) — não JSONB — [ADR-003](../../../../docs/tecnico/arquitetura/adrs/adr-003-pipeline-stages-relacional.md).

---

> 💡 **Rastreabilidade:** este card **aponta** para a [matriz de rastreabilidade](../rastreabilidade.md) — fonte única da cadeia B-REQ → épico → feature → story → sprint → release. Não duplicar a matriz aqui.
>
> 🔁 **Regra viva:** mudou o escopo do épico? Atualize este card + [rastreabilidade.md](../rastreabilidade.md) + [índice de épicos](README.md) + [backlog](../../../../docs/produto/backlog/BACKLOG-LIST.md) no mesmo passo.

**Fim do documento.**
