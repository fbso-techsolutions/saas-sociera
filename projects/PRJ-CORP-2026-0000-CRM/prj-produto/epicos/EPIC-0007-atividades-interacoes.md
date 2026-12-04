# 🧭 EPIC-0007 — Atividades e Interações

| Campo | Valor |
|---|---|
| **Projeto** | Sociera · PRJ-CORP-2026-0000-CRM |
| **Épico** | `EPIC-0007` — Atividades e Interações |
| **B-REQs atendidas** | B-REQ-05 |
| **Features** | 3 — `FEATURE-0007.0001` … `FEATURE-0007.0003` |
| **Prioridade** | Onda 2-Should (Fase 1) |
| **Origem** | [PRD](../../PRD.md) · [requisitos de negócio](../../prj-negocio/requisitos/requisitos-negocio.md) · [domain.md](../../../../docs/tecnico/domain.md) |
| **Status** | 📝 Rascunho (2026-11-26) |

## 1. Objetivo — `[Núcleo]`

- **Problema:** sem tarefas e histórico de interações, o comercial perde o contexto do
  relacionamento.
- **Solução:** tarefas (com responsável/prazo) e interações vinculadas à Party, formando histórico.
- **Impacto:** relacionamento rastreável e rotina comercial organizada.

## 2. Personas de usuário — `[Enriquecimento]`

| Persona | Descrição | Necessidades neste épico |
|---|---|---|
| Usuário do comercial | Executa a rotina de relacionamento | Tarefas com prazo e registro de contatos |
| Gestor comercial | Acompanha a execução | Visão do histórico e das próximas ações |

## 3. Jornadas de alto nível — `[Enriquecimento]`

**Jornada 1 — Agendar e concluir uma tarefa**
1. Criar tarefa vinculada à Party ou ao deal.
2. Definir responsável e prazo.
3. Concluir e manter o histórico.
> 🏷️ Atende `B-REQ-05`

**Jornada 2 — Registrar uma interação**
1. Abrir a Party.
2. Registrar contato (canal, resumo, data).
3. Interação compõe o histórico do relacionamento.
> 🏷️ Atende `B-REQ-05`

## 4. Requisitos de negócio — `[Núcleo · opcional não-funcional]`

### Funcionais (alto nível)
- Tarefas com responsável, prazo e status.
- Interações vinculadas à Party.
- Histórico consolidado do relacionamento.

### Não-funcionais / restrições (opcional)
- Sem PII em logs; isolamento por tenant.
- Histórico preservado para consulta.

## 5. Métricas de sucesso — `[Enriquecimento]`

| KPI | Meta |
|---|---|
| Tarefas com responsável e prazo | 100% |
| Interações registradas por relacionamento | — (medir após operação) |
| Tarefas atrasadas | — (medir após operação) |

## 6. Valor de negócio — `[Enriquecimento · insumo do WSJF]`

| Critério | Avaliação | Justificativa |
|---|---|---|
| Valor de negócio | Médio | Organiza a rotina e preserva contexto |
| Criticidade de tempo | Médio | Pode entrar depois do núcleo Party + Deals |
| Redução de risco / oportunidade | Médio | Evita perda de histórico comercial |

## 7. Features derivadas — `[Núcleo]`

| Feature | Card | Stories |
|---|---|---|
| `FEATURE-0007.0001` — Tarefas (responsável, prazo, status) | — (sem card) | — |
| `FEATURE-0007.0002` — Interações (registro de contato) | — (sem card) | — |
| `FEATURE-0007.0003` — Histórico do relacionamento | — (sem card) | — |

## 8. Fora do escopo — `[Núcleo]`

- Tickets/SLA de atendimento (EPIC-0010/0011 — Fase 2).
- Automação de lembretes (evolução).

## 9. Decisões pendentes deste documento

1. `[ ]` Escopo exato de tarefas/interações no MVP (enxuto).

---

> 💡 **Rastreabilidade:** este card **aponta** para a [matriz de rastreabilidade](../rastreabilidade.md) — fonte única da cadeia B-REQ → épico → feature → story → sprint → release. Não duplicar a matriz aqui.
>
> 🔁 **Regra viva:** mudou o escopo do épico? Atualize este card + [rastreabilidade.md](../rastreabilidade.md) + [índice de épicos](README.md) + [backlog](../../../../docs/produto/backlog/BACKLOG-LIST.md) no mesmo passo.

**Fim do documento.**
