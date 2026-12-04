# 🔐 Matriz RBAC — papéis × recursos

> **Fonte única** da autorização do Sociera (PENDENCY-0011). Feature cards, stories e tasks
> **apontam** para cá — não copiam a matriz. Baseline corporativo:
> [SECURITY.md](https://github.com/fbso-techsolutions/platform-standards/blob/main/standards/security/SECURITY.md).
>
> **Status:** ✅ Aprovada (2026-12-04) · **Dono:** PM/PO + Tech Lead · **Revisão:** a cada novo recurso.

## 1. Princípios

1. **Deny-by-default:** rota nova nasce bloqueada até declarar a permissão exigida.
2. **Claims only:** papéis/permissões vêm exclusivamente do token OIDC; nada de papel forjado em
   corpo, query ou header.
3. **Menor privilégio:** cada papel recebe só o necessário para a sua função.
4. **Sem admin global:** `tenant_admin` administra **o próprio tenant**; não existe superusuário de
   negócio atravessando tenants.
5. **Permissão = `recurso:ação`**, com recurso no singular (`party`, `lead`).

## 2. Papéis humanos (MVP)

| Papel (client role) | Rótulo | Para quem |
|---|---|---|
| `tenant_admin` | Administrador do tenant | Responsável pela organização no SaaS |
| `sales` | Comercial | Opera cadastro, leads e (a partir da Sprint 3) o funil |
| `viewer` | Consulta | Acompanha dados sem alterar nada |

Papéis são **client roles** do client `sociera-web` no realm `sociera` e chegam no token via
mapper de roles. A criação no `realm-export.json` é entregue pela
[TASK-0011](../../../projects/PRJ-CORP-2026-0000-CRM/prj-tecnico/tasks/TASK-0011-rbac-keycloak.md).

## 3. Matriz de permissões

| Permissão | `tenant_admin` | `sales` | `viewer` | Conta de serviço do portal |
|---|:---:|:---:|:---:|:---:|
| `party:read` | ✅ | ✅ | ✅ | — |
| `party:write` | ✅ | ✅ | — | — |
| `lead:read` | ✅ | ✅ | ✅ | — |
| `lead:write` | ✅ | ✅ | — | ✅ (escopo `leads:write`) |
| `user:manage` | ✅ | — | — | — |
| `role:read` | ✅ | — | — | — |

Regras associadas:

- `tenant_admin` é o **único** que convida usuários e atribui papéis (`user:manage`).
- `viewer` é somente leitura em Parties e Leads.
- `sales` não gerencia usuários/papéis.
- Recursos futuros (deal, pipeline, activity) entram na matriz **antes** da respectiva feature.

## 4. Conta de serviço do portal

O `portal-fbso` não é usuário humano: autentica por **client credentials** com um client de serviço
(`svc-portal`, criado na TASK-0011) e recebe **apenas** o escopo `leads:write` do contrato de
ingestão ([openapi-ingestao-leads.yaml](../arquitetura/integracoes/contratos/openapi-ingestao-leads.yaml)).

- A conta de serviço **não** tem papel humano e **não** acessa `GET /v1/leads`.
- Escopos externos (`leads:read`/`leads:write`) gateiam a superfície da API; permissões RBAC
  (`lead:read`/`lead:write`) gateiam a ação. Para tokens humanos, as client roles são a fonte;
  para o serviço, o escopo é a fonte.

## 5. Como o backend aplica

1. Valida o token OIDC (assinatura, expiração, issuer) — `BR-0001`.
2. Extrai `tenant_id` e papéis/permissões **do token** — `BR-0002`.
3. Verifica a permissão exigida pela rota/ação; ausência → **403** sem persistir nada.
4. Rotas sem permissão declarada permanecem bloqueadas (deny-by-default) — `BR-0006`.

Implementação e testes: [TASK-0012](../../../projects/PRJ-CORP-2026-0000-CRM/prj-tecnico/tasks/TASK-0012-rbac-autorizacao.md).

## 6. Governança

- **Mudou a matriz?** Atualize este documento **e** a feature/story/task afetada no mesmo passo.
- Nova permissão exige: recurso, ação, papéis que a recebem e teste 200/403.
- A matriz é versionada no Git; o histórico de mudanças é o próprio `git log` deste arquivo.

## 7. Referências

- [FEATURE-0002.0003 — RBAC](../../../projects/PRJ-CORP-2026-0000-CRM/prj-produto/features/FEATURE-0002.0003-rbac.md)
- [US-FEAT-0002.0003-0005 — RBAC por recurso/ação](../../../projects/PRJ-CORP-2026-0000-CRM/prj-produto/user-stories/US-FEAT-0002.0003-0005-rbac-recursos.md)
- [ADR-002 — multi-tenant em duas camadas](../arquitetura/adrs/adr-002-multi-tenant-duas-camadas.md)
- [PENDENCY-0011](../../../projects/PRJ-CORP-2026-0000-CRM/pendencias.md)
