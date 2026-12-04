# 💬 User Story: US-FEAT-0009.0001-0007 — Publicar o contrato de ingestão de leads

| Campo | Valor |
|---|---|
| **Projeto** | Sociera by FBSO · PRJ-CORP-2026-0000-CRM |
| **Mapeamento ágil** | [EPIC-0009](../epicos/EPIC-0009-ingestao-leads-portal.md) ➔ [FEATURE-0009.0001](../features/FEATURE-0009.0001-contrato-solucao-lead.md) ➔ `US-FEAT-0009.0001-0007` |
| **Prioridade** | Must |
| **Data-alvo** | Sprint 2 (período a confirmar) |
| **Estimativa** | 3 pontos |
| **Rastreio** | B-REQ-06 |
| **Versão** | 0.1 — rascunho |
| **Status** | 📝 Rascunho (2026-12-04) |

## 1. Declaração da história

- **Como** time do `portal-fbso`,
- **quero** um contrato OpenAPI estável de ingestão de leads,
- **para** integrar o envio de leads sem retrabalho e sem quebrar o consumidor.

## 2. Cenários comportamentais de aceite (Gherkin)

### Cenário 1: contrato publicado
- **Dado que** o schema do lead e os erros foram acordados,
- **Quando** o contrato é publicado,
- **Então** a versão **1.0.0** está disponível com `POST /v1/leads` e `GET /v1/leads[/{id}]`.

### Cenário 2: consumidor consegue integrar
- **Dado que** o portal usa o contrato,
- **Quando** envia um lead de exemplo,
- **Então** o payload valida contra o schema e a documentação de integração está atualizada.

### Cenário 3: segurança e erros documentados
- **Dado que** o consumidor lê o contrato,
- **Quando** consulta segurança e erros,
- **Então** encontra OAuth2 (`leads:write`/`leads:read`) e erros RFC 9457.

## 3. Regras de negócio relacionadas

- **B-REQ-06** — receber leads do portal automaticamente — *[EPIC-0009](../epicos/EPIC-0009-ingestao-leads-portal.md)*.
- **`BR-0011`** — schema `1.0.0` do lead (`contact`/`interest`/`privacy` obrigatórios) — [contrato](../../../../docs/tecnico/arquitetura/integracoes/contratos/openapi-ingestao-leads.yaml).
- **`BR-0012`** — origem como texto livre normalizado + catálogo de referência — [integração §9](../../../../docs/tecnico/arquitetura/integracoes/integracao-ingestao-leads.md).
- URL base e escopos — [contrato](../../../../docs/tecnico/arquitetura/integracoes/contratos/openapi-ingestao-leads.yaml) (`PENDENCY-0007`).

## 4. Não funcionais

- API-First: contrato é a fonte; SDK/webhook derivados.
- Compatibilidade: mudanças breaking exigem nova versão.
- LGPD: consentimento e minimização de dados no schema.

**Verificação INVEST** ([guia §1](https://github.com/fbso-techsolutions/platform-standards/blob/main/standards/agile/guia-invest-enablers-spike.md)): **I** ✅ · **N** ✅ · **V** ✅ · **E** ✅ · **S** ✅ · **T** ✅.
