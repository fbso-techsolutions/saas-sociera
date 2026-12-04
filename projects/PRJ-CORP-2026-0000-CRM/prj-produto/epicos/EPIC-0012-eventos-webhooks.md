# 🧭 EPIC-0012 — Eventos e Webhooks

| Campo | Valor |
|---|---|
| **Projeto** | Sociera · PRJ-CORP-2026-0000-CRM |
| **Épico** | `EPIC-0012` — Eventos e Webhooks |
| **B-REQs atendidas** | B-REQ-09 |
| **Features** | 3 — `FEATURE-0012.0001` … `FEATURE-0012.0003` |
| **Prioridade** | Onda 3-Could (Fase 2) |
| **Origem** | [PRD](../../PRD.md) · [requisitos de negócio](../../prj-negocio/requisitos/requisitos-negocio.md) · [ADR-004](../../../../docs/tecnico/arquitetura/adrs/adr-004-mensageria-outbox-scheduler.md) |
| **Status** | 📝 Rascunho (2026-11-26) |

## 1. Objetivo — `[Núcleo]`

- **Problema:** integrações precisam de eventos confiáveis, sem perda (dual-write) e com
  consumidores idempotentes.
- **Solução:** Transactional Outbox, contratos de eventos versionados (JSON tipado) e webhooks.
- **Impacto:** base resiliente para integrações com os SaaS — guardrail da org
  ([guardrail-eventos-outbox](https://github.com/fbso-techsolutions/platform-standards/blob/main/standards/architecture/guardrail-eventos-outbox.md)).

## 2. Personas de usuário — `[Enriquecimento]`

| Persona | Descrição | Necessidades neste épico |
|---|---|---|
| Time de integração | Consome eventos de outros SaaS | Contratos versionados e entrega confiável |
| Time de engenharia | Opera a plataforma | Garantia de não perda e idempotência |

## 3. Jornadas de alto nível — `[Enriquecimento]`

**Jornada 1 — Publicar um evento de domínio**
1. Operação de negócio grava o evento na Outbox na mesma transação.
2. Relay do scheduler entrega o evento (webhook HTTP).
3. Consumidor processa de forma idempotente.
> 🏷️ Atende `B-REQ-09`

**Jornada 2 — Consumir um evento**
1. Consumidor recebe o evento versionado.
2. Valida o contrato e a idempotência.
3. Aplica o efeito sem duplicar.
> 🏷️ Atende `B-REQ-09`

## 4. Requisitos de negócio — `[Núcleo · opcional não-funcional]`

### Funcionais (alto nível)
- Transactional Outbox.
- Contratos de eventos versionados (JSON tipado).
- Webhooks de saída.

### Não-funcionais / restrições (opcional)
- Sem perda de evento (guardrail de Outbox).
- Consumidores idempotentes; relay via scheduler Quarkus (ADR-004).

## 5. Métricas de sucesso — `[Enriquecimento]`

| KPI | Meta |
|---|---|
| Eventos de domínio entregues | 100% |
| Eventos duplicados processados | 0 |
| Contratos de eventos versionados | 100% |

## 6. Valor de negócio — `[Enriquecimento · insumo do WSJF]`

| Critério | Avaliação | Justificativa |
|---|---|---|
| Valor de negócio | Alto | Base para todas as integrações com SaaS |
| Criticidade de tempo | Baixo | Fase 2 — habilita integrações futuras |
| Redução de risco / oportunidade | Alto | Evita perda de evento e acoplamento |

## 7. Features derivadas — `[Núcleo]`

| Feature | Card | Stories |
|---|---|---|
| `FEATURE-0012.0001` — Transactional Outbox | — *(sem card)* | — |
| `FEATURE-0012.0002` — Contratos de eventos versionados | — *(sem card)* | — |
| `FEATURE-0012.0003` — Webhooks de saída | — *(sem card)* | — |

## 8. Fora do escopo — `[Núcleo]`

- Mensageria dedicada (Kafka/RabbitMQ) — só se justificar por volume (PENDENCY-0004).
- Integração vertical concreta (EPIC-0013).

## 9. Decisões pendentes deste documento

1. `[ ]` Nomenclatura de eventos consolidada (ex.: `lead.created`, `deal.stage_changed`).
2. ✅ Relay da Outbox: scheduler Quarkus + webhook HTTP (sem broker no MVP) — [ADR-004](../../../../docs/tecnico/arquitetura/adrs/adr-004-mensageria-outbox-scheduler.md).

---

> 💡 **Rastreabilidade:** este card **aponta** para a [matriz de rastreabilidade](../rastreabilidade.md) — fonte única da cadeia B-REQ → épico → feature → story → sprint → release. Não duplicar a matriz aqui.
>
> 🔁 **Regra viva:** mudou o escopo do épico? Atualize este card + [rastreabilidade.md](../rastreabilidade.md) + [índice de épicos](README.md) + [backlog](../../../../docs/produto/backlog/BACKLOG-LIST.md) no mesmo passo.

**Fim do documento.**
