# 🚦 DoR — Sprint 2 (checklist consolidado)

> **Definition of Ready** das 4 stories comprometidas (+1 stretch) da Sprint 2 — checklist
> consolidado (guia Sprint Planning §6). Item obrigatório não marcado ⇒ volta ao refinamento.

| Critério (obrigatório) | US-0005 | US-0006 | US-0007 | US-0008 | US-0009 (stretch) |
|---|---|---|---|---|---|
| Objetivo claro | ✅ | ✅ | ✅ | ✅ | ✅ |
| Valor de negócio identificado | ✅ | ✅ | ✅ | ✅ | ✅ |
| Critérios de aceitação (Gherkin) | ✅ | ✅ | ✅ | ✅ | ✅ |
| Regras de negócio referenciadas | ✅ | ✅ | ✅ | ✅ | ✅ |
| Dependências conhecidas | ✅ | ✅ | ✅ | ✅ | ✅ |
| Requisitos técnicos conhecidos | ✅ | ✅ | ✅ | ✅ | ✅ |
| História suficientemente pequena | ✅ | ✅ | ✅ | ✅ | ✅ |
| Dúvidas esclarecidas | ✅ | ✅ | ✅ | ✅ | ✅ |
| PO validou (`✅ Revisado`) | ⬜ | ⬜ | ⬜ | ⬜ | ⬜ |

**Resultado:** **0/4 prontas** — as quatro decisões de produto estão fechadas (2026-12-04); falta a validação do PO (`✅ Revisado`) nas histórias.
- ✅ **US-0005:** matriz RBAC aprovada — [matriz RBAC](../../../../docs/tecnico/seguranca/rbac-matriz.md).
- ✅ **US-0006:** unicidade fiscal por tenant aprovada — [domain.md](../../../../docs/tecnico/domain.md).
- ✅ **US-0007 / US-0009:** schema do lead `1.0.0` + origem aprovados — [contrato](../../../../docs/tecnico/arquitetura/integracoes/contratos/openapi-ingestao-leads.yaml).
- ✅ **US-0008:** idempotência (retenção 7 dias) e dedup por e-mail (`ASSOCIATED`) aprovadas — [integração §5/§6](../../../../docs/tecnico/arquitetura/integracoes/integracao-ingestao-leads.md).

> **Stories:** [US-0005](../user-stories/US-FEAT-0002.0003-0005-rbac-recursos.md) · [US-0006](../user-stories/US-FEAT-0003.0001-0006-cadastro-parties.md) · [US-0007](../user-stories/US-FEAT-0009.0001-0007-contrato-ingestao-leads.md) · [US-0008](../user-stories/US-FEAT-0009.0002-0008-endpoint-ingestao-lead.md) · [US-0009](../user-stories/US-FEAT-0009.0003-0009-mapeamento-campos-origem.md).
