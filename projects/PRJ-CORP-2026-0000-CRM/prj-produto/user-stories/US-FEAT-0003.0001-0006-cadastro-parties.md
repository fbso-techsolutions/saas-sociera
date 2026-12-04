# 💬 User Story: US-FEAT-0003.0001-0006 — Cadastrar e consultar Parties (PF/PJ)

| Campo | Valor |
|---|---|
| **Projeto** | Sociera by FBSO · PRJ-CORP-2026-0000-CRM |
| **Mapeamento ágil** | [EPIC-0003](../epicos/EPIC-0003-cadastro-parties.md) ➔ [FEATURE-0003.0001](../features/FEATURE-0003.0001-cadastro-parties.md) ➔ `US-FEAT-0003.0001-0006` |
| **Prioridade** | Must |
| **Data-alvo** | Sprint 2 (período a confirmar) |
| **Estimativa** | 8 pontos |
| **Rastreio** | B-REQ-02 |
| **Versão** | 0.1 — rascunho |
| **Status** | 📝 Rascunho (2026-12-04) |

## 1. Declaração da história

- **Como** usuário do comercial,
- **quero** cadastrar e consultar pessoas e organizações,
- **para** manter o relacionamento em um cadastro único, reutilizável em leads, clientes e parceiros.

## 2. Cenários comportamentais de aceite (Gherkin)

### Cenário 1: cadastrar uma Party
- **Dado que** informo tipo (`INDIVIDUAL`/`ORGANIZATION`), nome e dados de contato,
- **Quando** envio a criação,
- **Então** recebo **201** com o `id` e o registro fica associado ao tenant do token.

### Cenário 2: consultar apenas o próprio tenant
- **Dado que** existem Parties de dois tenants,
- **Quando** listo ou detalho uma Party,
- **Então** só vejo as do meu tenant (cross-tenant retorna **404**/vazio).

### Cenário 3: identificador fiscal duplicado no tenant
- **Dado que** já existe uma Party com o mesmo CPF/CNPJ no meu tenant,
- **Quando** tento cadastrar outra,
- **Então** recebo **409** e o cadastro original é preservado.

## 3. Regras de negócio relacionadas

- **`BR-0002`** / **`BR-0004`** — tenant sempre do token — *[FEATURE-0002.0001 §3](../features/FEATURE-0002.0001-autenticacao-oidc.md)*.
- **`BR-0005`** — RLS fail-closed — *[FEATURE-0002.0004 §3](../features/FEATURE-0002.0004-segregacao-multi-tenant.md)*.
- Unicidade fiscal por tenant — [domain.md](../../../../docs/tecnico/domain.md) (`BR-0009`).

## 4. Não funcionais

- RLS na tabela `parties` + `@Filter` de tenant na aplicação (duas camadas — ADR-002).
- Sem PII em logs; validação de CPF/CNPJ e e-mail.
- Teste de isolamento cross-tenant obrigatório (DoD).

**Verificação INVEST** ([guia §1](https://github.com/fbso-techsolutions/platform-standards/blob/main/standards/agile/guia-invest-enablers-spike.md)): **I** ✅ · **N** ✅ · **V** ✅ · **E** ✅ · **S** ✅ · **T** ✅.
