# 💬 User Story: US-FEAT-0009.0002-0008 — Receber leads do portal com idempotência

| Campo | Valor |
|---|---|
| **Projeto** | Sociera by FBSO · PRJ-CORP-2026-0000-CRM |
| **Mapeamento ágil** | [EPIC-0009](../epicos/EPIC-0009-ingestao-leads-portal.md) ➔ [FEATURE-0009.0002](../features/FEATURE-0009.0002-endpoint-ingestao-lead.md) ➔ `US-FEAT-0009.0002-0008` |
| **Prioridade** | Must |
| **Data-alvo** | Sprint 2 (período a confirmar) |
| **Estimativa** | 8 pontos |
| **Rastreio** | B-REQ-06 |
| **Versão** | 0.1 — rascunho |
| **Status** | 📝 Rascunho (2026-12-04) |

## 1. Declaração da história

- **Como** portal,
- **quero** enviar um lead via API e receber confirmação idempotente,
- **para** não perder nem duplicar leads em caso de retry.

## 2. Cenários comportamentais de aceite (Gherkin)

### Cenário 1: primeiro envio
- **Dado que** envio um lead novo com `Idempotency-Key`,
- **Quando** o endpoint processa,
- **Então** recebo **201** com o `id` e o lead é persistido como Party (role `LEAD`).

### Cenário 2: retry com a mesma chave
- **Dado que** reenvio o mesmo conteúdo com a mesma `Idempotency-Key`,
- **Quando** o endpoint processa,
- **Então** recebo **200** com o resultado original, sem duplicar.

### Cenário 3: e-mail já existente no tenant
- **Dado que** o e-mail já pertence a uma Party do tenant,
- **Quando** envio um lead com chave nova,
- **Então** recebo **409 `DUPLICATED`** (dedup) e nenhum cadastro duplicado é criado.

### Cenário 4: evento na Outbox
- **Dado que** o lead foi persistido,
- **Quando** a transação commita,
- **Então** o evento `lead.created` está na Outbox, na mesma transação.

## 3. Regras de negócio relacionadas

- **B-REQ-06** — receber leads do portal automaticamente — *[EPIC-0009](../epicos/EPIC-0009-ingestao-leads-portal.md)*.
- **`BR-0002`** / **`BR-0004`** — tenant sempre do token.
- **`BR-0005`** — RLS fail-closed.
- Idempotência/dedup — [PENDENCY-0014](../../pendencias.md).

## 4. Não funcionais

- `Idempotency-Key` obrigatória; retenção definida pela política operacional.
- Erros RFC 9457 (`application/problem+json`).
- Sem PII em logs; consentimento LGPD validado.
- Teste de isolamento cross-tenant obrigatório (DoD).

**Verificação INVEST** ([guia §1](https://github.com/fbso-techsolutions/platform-standards/blob/main/standards/agile/guia-invest-enablers-spike.md)): **I** ✅ · **N** ✅ · **V** ✅ · **E** ✅ · **S** ✅ · **T** ✅.
