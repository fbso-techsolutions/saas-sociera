# 💬 User Story: US-FEAT-0009.0003-0009 — Mapear campos e origem de aquisição

| Campo | Valor |
|---|---|
| **Projeto** | Sociera by FBSO · PRJ-CORP-2026-0000-CRM |
| **Mapeamento ágil** | [EPIC-0009](../epicos/EPIC-0009-ingestao-leads-portal.md) ➔ [FEATURE-0009.0003](../features/FEATURE-0009.0003-mapeamento-campos-origem.md) ➔ `US-FEAT-0009.0003-0009` |
| **Prioridade** | Must |
| **Data-alvo** | Sprint 2 (stretch — se houver capacidade) |
| **Estimativa** | 3 pontos |
| **Rastreio** | B-REQ-06 |
| **Versão** | 0.1 — rascunho |
| **Status** | 📝 Rascunho (2026-12-04) |

## 1. Declaração da história

- **Como** comercial,
- **quero** que o lead chegue com os campos e a origem de aquisição preenchidos,
- **para** qualificar o lead e medir a eficácia dos canais.

## 2. Cenários comportamentais de aceite (Gherkin)

### Cenário 1: mapeamento 1:1
- **Dado que** o portal envia contato, interesse e organização,
- **Quando** o lead é persistido,
- **Então** os campos são mapeados para o schema do lead sem perda.

### Cenário 2: origem preservada
- **Dado que** o portal envia `source`/`medium`/`campaign`,
- **Quando** o lead é persistido,
- **Então** a origem é gravada e validada contra os valores canônicos.

### Cenário 3: consentimento inválido
- **Dado que** o consentimento LGPD está ausente ou inválido,
- **Quando** o lead é enviado,
- **Então** recebo **400** e nada é persistido.

## 3. Regras de negócio relacionadas

- **B-REQ-06** — receber leads do portal automaticamente — *[EPIC-0009](../epicos/EPIC-0009-ingestao-leads-portal.md)*.
- **`BR-0013`** — mapeamento 1:1 dos campos do formulário — [contrato](../../../../docs/tecnico/arquitetura/integracoes/contratos/openapi-ingestao-leads.yaml).
- **`BR-0012`** — `source`/`medium`/`campaign` como texto livre normalizado + catálogo de referência — [integração §9](../../../../docs/tecnico/arquitetura/integracoes/integracao-ingestao-leads.md).
- **`BR-0014`** — aviso de privacidade obrigatório; marketing opt-in separado — [integração §5](../../../../docs/tecnico/arquitetura/integracoes/integracao-ingestao-leads.md).

## 4. Não funcionais

- Origem normalizada (trim/lowercase); catálogo de referência **não** bloqueia campanha nova.
- Sem PII em logs.
- Testes de mapeamento e de consentimento.

**Verificação INVEST** ([guia §1](https://github.com/fbso-techsolutions/platform-standards/blob/main/standards/agile/guia-invest-enablers-spike.md)): **I** ✅ · **N** ✅ · **V** ✅ · **E** ✅ · **S** ✅ · **T** ✅.
