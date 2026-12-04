# ⚙️ TASK-0017 — Leads: endpoint, idempotência e Outbox

| Campo | Valor |
|---|---|
| **Origem** | [US-FEAT-0009.0002-0008](../../prj-produto/user-stories/US-FEAT-0009.0002-0008-endpoint-ingestao-lead.md) |
| **Projeto** | Sociera by FBSO · PRJ-CORP-2026-0000-CRM |
| **Sprint** | [Sprint 2](../../prj-produto/sprints/sprint-0002-rbac-parties-leads.md) |
| **Dono** | Thiago Daniel · apoio Patricia Varra (QA) |
| **Esforço** | 10h |
| **Depende de** | [TASK-0016](TASK-0016-leads-modelo-dedup.md) |

## 1. Objetivo

Implementar a ingestão de leads (`POST /v1/leads`) com idempotência, dedup e evento na Outbox, além
das consultas `GET /v1/leads` e `GET /v1/leads/{leadId}`.

## 2. O que implementar/entregar

- `LeadIngestionPort` + `LeadIngestionAdapter` (ACL) + `LeadMapper`.
- `POST /v1/leads`: `Idempotency-Key` obrigatória; 201 novo, 200 replay, 409 conteúdo divergente.
- Dedup por e-mail no tenant → 409 `DUPLICATED`.
- Evento `lead.created` na Outbox na mesma transação (`OutboxWriter` + `@TenantAware`).
- `GET /v1/leads` (filtros/paginação) e `GET /v1/leads/{leadId}`.
- Erros RFC 9457 e consentimento LGPD (400 quando inválido).
- Testes: 201/200/409/400, cross-tenant e Outbox.

## 3. Critério de saída

- [ ] Lead novo retorna 201 e é persistido como Party (LEAD) com origem.
- [ ] Retry idempotente não duplica (200) e conflito retorna 409.
- [ ] `lead.created` na Outbox na mesma transação.
- [ ] Testes verdes no CI.

## 4. Execução (log)

| Data | Ação/Comando | Resultado esperado | Resultado obtido |
|---|---|---|---|
| — | — | — | — (a preencher) |

**Decisões/desvios:** — (a preencher)

## 5. Runbook

### 5.1 Validar

```bash
cd backend
./mvnw -B -pl app -am test -Dtest='*Lead*' -Dsurefire.failIfNoSpecifiedTests=false
```

### 5.2 Manual

```bash
KEY=$(uuidgen)
curl -i -X POST http://localhost:8080/v1/leads \
  -H "Authorization: Bearer $TOKEN" -H "Content-Type: application/json" \
  -H "Idempotency-Key: $KEY" \
  -d '{"contact":{"name":"Ana","email":"ana@ex.com"},"interest":{"category":"SAAS"},"privacy":{"consent":true,"version":"1.0","timestamp":"2026-12-04T12:00:00Z"}}'
# repetir com a mesma chave → 200 (replay)
```
