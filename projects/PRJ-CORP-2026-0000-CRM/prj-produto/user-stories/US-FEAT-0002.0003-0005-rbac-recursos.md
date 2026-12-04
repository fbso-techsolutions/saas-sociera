# 💬 User Story: US-FEAT-0002.0003-0005 — Aplicar RBAC por recurso/ação

| Campo | Valor |
|---|---|
| **Projeto** | Sociera by FBSO · PRJ-CORP-2026-0000-CRM |
| **Mapeamento ágil** | [EPIC-0002](../epicos/EPIC-0002-identidade-multi-tenancy.md) ➔ [FEATURE-0002.0003](../features/FEATURE-0002.0003-rbac.md) ➔ `US-FEAT-0002.0003-0005` |
| **Prioridade** | Should |
| **Data-alvo** | Sprint 2 (período a confirmar) |
| **Estimativa** | 5 pontos |
| **Rastreio** | B-REQ-01 |
| **Versão** | 0.1 — rascunho |
| **Status** | 📝 Rascunho (2026-12-04) |

## 1. Declaração da história

- **Como** administrador do tenant,
- **quero** que cada usuário só execute as ações permitidas pelo seu papel,
- **para** proteger os dados e as operações do tenant.

## 2. Cenários comportamentais de aceite (Gherkin)

### Cenário 1: usuário com permissão executa a ação
- **Dado que** meu papel possui a permissão `party:write`,
- **Quando** eu crio uma Party,
- **Então** a operação é aceita (201) e o registro é persistido.

### Cenário 2: usuário sem permissão é bloqueado
- **Dado que** meu papel não possui a permissão `party:write`,
- **Quando** eu tento criar uma Party,
- **Então** recebo **403** e nenhum registro é persistido.

### Cenário 3: papéis vêm do token
- **Dado que** envio um papel/permissão forjado no corpo ou header,
- **Quando** a operação é autorizada,
- **Então** o RBAC usa apenas as claims do token (o forjado é ignorado).

## 3. Regras de negócio relacionadas

- **`BR-0001`** — toda rota de API exige token OIDC válido — *[FEATURE-0002.0001 §3](../features/FEATURE-0002.0001-autenticacao-oidc.md)*.
- **`BR-0002`** — o tenant é sempre derivado do token — *[FEATURE-0002.0001 §3](../features/FEATURE-0002.0001-autenticacao-oidc.md)*.
- Matriz de papéis × recursos — [matriz RBAC](../../../../docs/tecnico/seguranca/rbac-matriz.md).

## 4. Não funcionais

- Deny-by-default: rota nova nasce sem permissão até ser declarada.
- Permissões mapeadas a roles/client roles do Keycloak; sem autorização hardcoded por usuário.
- Testes de 200/403 por recurso e ação.

**Verificação INVEST** ([guia §1](https://github.com/fbso-techsolutions/platform-standards/blob/main/standards/agile/guia-invest-enablers-spike.md)): **I** ✅ · **N** ✅ · **V** ✅ · **E** ✅ · **S** ✅ · **T** ✅.
