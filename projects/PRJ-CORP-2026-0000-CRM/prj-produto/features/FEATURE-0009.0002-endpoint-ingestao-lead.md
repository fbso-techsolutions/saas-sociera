# ✨ FEATURE-0009.0002 — Endpoint de ingestão de lead

| Campo | Valor |
|---|---|
| **Projeto** | Sociera by FBSO · PRJ-CORP-2026-0000-CRM |
| **Épico** | [EPIC-0009 — Ingestão de Leads do Portal](../epicos/EPIC-0009-ingestao-leads-portal.md) |
| **B-REQ dona** | B-REQ-06 |
| **Prioridade** | Onda 1-Must (MVP) |
| **Requisitos** | B-REQ-06 |
| **Depende de** | FEATURE-0009.0001 (contrato) |
| **Entra depois** | FEATURE-0009.0003 (mapeamento) |
| **User stories** | [US-0008 — Endpoint de ingestão](../user-stories/US-FEAT-0009.0002-0008-endpoint-ingestao-lead.md) |
| **🔒 Travada por** | — (livre) |
| **Status** | 📝 Rascunho — Sprint 2 (2026-12-04) |

## 1. Objetivo de negócio

Receber leads do portal via API/webhook e persistir como Party (role LEAD), com idempotência e
retry (guardrail de eventos).

## 2. Escopo

### Entra
- Endpoint de ingestão de lead (webhook/API).
- Idempotência e tratamento de falha (não perde lead).

### Fora (nesta feature)
- Mapeamento de campos/origem → FEATURE-0009.0003.
- Enriquecimento por IA → EPIC-0016.

## 3. Regras de negócio

| ID | Regra |
|---|---|
| BR-0001 | Toda rota de API exige token OIDC válido, exceto healthcheck. |
| BR-0002 | O tenant é sempre derivado do token autenticado — nunca de parâmetro do cliente. |
| BR-0005 | Sem `app.current_tenant` definido, o banco nega acesso (fail-closed). |
| BR-0015 | `Idempotency-Key` obrigatória (escopo por tenant, retenção 7 dias): mesma chave+conteúdo → 200 replay; conteúdo divergente → 409 `IDEMPOTENCY_KEY_REUSED`; sem chave → 400 — [integração §5](../../../../docs/tecnico/arquitetura/integracoes/integracao-ingestao-leads.md). |
| BR-0016 | Dedup por e-mail normalizado no tenant → **201** com `status: ASSOCIATED` e `duplicate: true` (novo Lead ligado à Party existente; sem 409). |
| BR-0017 | Evento `lead.created` gravado na Outbox na mesma transação ([ADR-004](../../../../docs/tecnico/arquitetura/adrs/adr-004-mensageria-outbox-scheduler.md)). |

## 4. Fluxo

```mermaid
flowchart LR
    A["POST /v1/leads + Idempotency-Key"] --> B{"Chave já usada?"}
    B -->|"sim, mesmo conteúdo"| C["200 replay"]
    B -->|"sim, conteúdo divergente"| D["409 IDEMPOTENCY_KEY_REUSED"]
    B -->|"não"| E{"E-mail já existe no tenant?"}
    E -->|"sim"| F["Cria Lead (ASSOCIATED) + Outbox"]
    E -->|"não"| G["Cria Party + Lead (NEW) + Outbox"]
    F --> H["201 + duplicate=true"]
    G --> I["201 + duplicate=false"]
```

## 5. User stories desta feature

| ID | História | Critérios |
|---|---|---|
| [US-FEAT-0009.0002-0008](../user-stories/US-FEAT-0009.0002-0008-endpoint-ingestao-lead.md) | Receber leads do portal com idempotência | 4 AC |

## 6. Pendências resolvidas → hub

1. ✅ `PENDENCY-0014` — idempotência (retenção 7 dias) e dedup por e-mail (`ASSOCIATED`, sem 409) → [hub](../../pendencias.md).

## 7. Critérios de aceite da feature (DoD)

- [ ] Lead enviado é persistido e retorna **201** (novo/associado) ou **200** (replay idempotente).

## 8. Decisões pendentes deste documento

1. ✅ Idempotência e dedup aprovadas (2026-12-04) — [integração §5/§6](../../../../docs/tecnico/arquitetura/integracoes/integracao-ingestao-leads.md).
