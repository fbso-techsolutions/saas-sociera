# 🧭 EPIC-0010 — Atendimento (Tickets)

| Campo | Valor |
|---|---|
| **Projeto** | Sociera · PRJ-CORP-2026-0000-CRM |
| **Épico** | `EPIC-0010` — Atendimento (Tickets) |
| **B-REQs atendidas** | B-REQ-08 |
| **Features** | 3 — `FEATURE-0010.0001` … `FEATURE-0010.0003` |
| **Prioridade** | Onda 3-Could (Fase 2) |
| **Origem** | [PRD](../../PRD.md) · [requisitos de negócio](../../prj-negocio/requisitos/requisitos-negocio.md) · [rastreabilidade](../rastreabilidade.md) |
| **Status** | 📝 Rascunho (2026-11-26) |

## 1. Objetivo — `[Núcleo]`

- **Problema:** o pós-venda/sustentação precisa registrar e acompanhar solicitações de clientes.
- **Solução:** filas, tickets, responsáveis e histórico — inspirado em ITIL 4.
- **Impacto:** suporte à operação de Sustentação & Serviços da FBSO.

## 2. Personas de usuário — `[Enriquecimento]`

| Persona | Descrição | Necessidades neste épico |
|---|---|---|
| Analista de atendimento | Responde às solicitações dos clientes | Fila organizada, ticket com responsável e status |
| Gestor de atendimento | Acompanha a operação de suporte | Visão das filas e do histórico de atendimento |

## 3. Jornadas de alto nível — `[Enriquecimento]`

**Jornada 1 — Abrir e atender um ticket**
1. Solicitação do cliente é registrada na fila.
2. Analista assume o ticket e define o responsável.
3. Atendimento avança com status e histórico.
> 🏷️ Atende `B-REQ-08`

**Jornada 2 — Consultar o histórico de atendimento**
1. Gestor seleciona a fila ou o cliente.
2. Sistema retorna os tickets e suas interações.
3. Histórico sustenta a continuidade do atendimento.
> 🏷️ Atende `B-REQ-08`

## 4. Requisitos de negócio — `[Núcleo · opcional não-funcional]`

### Funcionais (alto nível)
- Filas de atendimento.
- Tickets com abertura, responsável e status.
- Histórico de atendimento por ticket.

### Não-funcionais / restrições (opcional)
- Isolamento por tenant em filas e tickets.
- Modelo inspirado em ITIL 4 (sem implementar o framework integralmente).

## 5. Métricas de sucesso — `[Enriquecimento]`

| KPI | Meta |
|---|---|
| Tickets com responsável e status | 100% |
| Tickets com histórico de atendimento | 100% |
| Tempo de primeira resposta | — (medir após operação) |

## 6. Valor de negócio — `[Enriquecimento · insumo do WSJF]`

| Critério | Avaliação | Justificativa |
|---|---|---|
| Valor de negócio | Médio | Estrutura o pós-venda/sustentação |
| Criticidade de tempo | Baixo | Fase 2 — depende do núcleo do CRM |
| Redução de risco / oportunidade | Médio | Organiza e torna rastreável o atendimento |

## 7. Features derivadas — `[Núcleo]`

| Feature | Card | Stories |
|---|---|---|
| `FEATURE-0010.0001` — Filas de atendimento | — *(sem card)* | — |
| `FEATURE-0010.0002` — Tickets (abertura, responsável, status) | — *(sem card)* | — |
| `FEATURE-0010.0003` — Histórico de atendimento | — *(sem card)* | — |

## 8. Fora do escopo — `[Núcleo]`

- SLAs e escalonamento (EPIC-0011).
- Base de conhecimento (EPIC-0011).

## 9. Decisões pendentes deste documento

1. `[ ]` Modelo de filas e responsáveis (papéis RBAC) — no refinamento da Fase 2.

---

> 💡 **Rastreabilidade:** este card **aponta** para a [matriz de rastreabilidade](../rastreabilidade.md) — fonte única da cadeia B-REQ → épico → feature → story → sprint → release. Não duplicar a matriz aqui.
>
> 🔁 **Regra viva:** mudou o escopo do épico? Atualize este card + [rastreabilidade.md](../rastreabilidade.md) + [índice de épicos](README.md) + [backlog](../../../../docs/produto/backlog/BACKLOG-LIST.md) no mesmo passo.

**Fim do documento.**
