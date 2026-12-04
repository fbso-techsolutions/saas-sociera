# 🧭 EPIC-0011 — SLA e Base de Conhecimento

| Campo | Valor |
|---|---|
| **Projeto** | Sociera · PRJ-CORP-2026-0000-CRM |
| **Épico** | `EPIC-0011` — SLA e Base de Conhecimento |
| **B-REQs atendidas** | B-REQ-08 |
| **Features** | 3 — `FEATURE-0011.0001` … `FEATURE-0011.0003` |
| **Prioridade** | Onda 3-Could (Fase 2) |
| **Origem** | [PRD](../../PRD.md) · [requisitos de negócio](../../prj-negocio/requisitos/requisitos-negocio.md) · [rastreabilidade](../rastreabilidade.md) |
| **Status** | 📝 Rascunho (2026-11-26) |

## 1. Objetivo — `[Núcleo]`

- **Problema:** contratos de sustentação têm prazos (SLA); sem regras e escalonamento, não há como
  cumprir.
- **Solução:** prazos/SLA, regras de escalonamento e base de conhecimento — inspirado em ITIL 4.
- **Impacto:** atendimento com nível de serviço e conhecimento reaproveitável.

## 2. Personas de usuário — `[Enriquecimento]`

| Persona | Descrição | Necessidades neste épico |
|---|---|---|
| Gestor de atendimento | Responde pelo cumprimento do SLA | Prazos por fila/contrato e regras de escalonamento |
| Analista de atendimento | Resolve os tickets | Base de conhecimento para reuso de soluções |

## 3. Jornadas de alto nível — `[Enriquecimento]`

**Jornada 1 — Cumprir um SLA**
1. Ticket é aberto em uma fila com prazo contratado.
2. Sistema acompanha o prazo e aplica a regra de escalonamento.
3. Atendimento é priorizado conforme o SLA.
> 🏷️ Atende `B-REQ-08`

**Jornada 2 — Reaproveitar conhecimento**
1. Analista consulta a base de conhecimento.
2. Encontra a solução de um caso semelhante.
3. Registra/atualiza o artigo para reuso.
> 🏷️ Atende `B-REQ-08`

## 4. Requisitos de negócio — `[Núcleo · opcional não-funcional]`

### Funcionais (alto nível)
- Regras iniciais de SLA (prazos por fila/contrato).
- Regras de escalonamento.
- Base de conhecimento.

### Não-funcionais / restrições (opcional)
- Escalonamento inspirado em ITIL 4.
- Isolamento por tenant nos prazos e artigos.

## 5. Métricas de sucesso — `[Enriquecimento]`

| KPI | Meta |
|---|---|
| Tickets com SLA aplicado | 100% dos tickets elegíveis |
| Cumprimento de SLA | — (medir após operação) |
| Artigos de conhecimento reutilizados | — (medir após operação) |

## 6. Valor de negócio — `[Enriquecimento · insumo do WSJF]`

| Critério | Avaliação | Justificativa |
|---|---|---|
| Valor de negócio | Médio | Formaliza o nível de serviço contratado |
| Criticidade de tempo | Baixo | Fase 2 — evolui sobre os tickets |
| Redução de risco / oportunidade | Médio | Reduz descumprimento de SLA e retrabalho |

## 7. Features derivadas — `[Núcleo]`

| Feature | Card | Stories |
|---|---|---|
| `FEATURE-0011.0001` — Regras iniciais de SLA | — *(sem card)* | — |
| `FEATURE-0011.0002` — Escalonamento | — *(sem card)* | — |
| `FEATURE-0011.0003` — Base de conhecimento | — *(sem card)* | — |

## 8. Fora do escopo — `[Núcleo]`

- Automação complexa de escalonamento (evolução — eventos/Kestra).
- Marketplace de processos (pós-tração).

## 9. Decisões pendentes deste documento

1. `[ ]` Escopo inicial de SLA (prazos por fila/contrato).

---

> 💡 **Rastreabilidade:** este card **aponta** para a [matriz de rastreabilidade](../rastreabilidade.md) — fonte única da cadeia B-REQ → épico → feature → story → sprint → release. Não duplicar a matriz aqui.
>
> 🔁 **Regra viva:** mudou o escopo do épico? Atualize este card + [rastreabilidade.md](../rastreabilidade.md) + [índice de épicos](README.md) + [backlog](../../../../docs/produto/backlog/BACKLOG-LIST.md) no mesmo passo.

**Fim do documento.**
