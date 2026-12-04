# 🧭 EPIC-0002 — Identidade e Multi-tenancy

| Campo | Valor |
|---|---|
| **Projeto** | Sociera · PRJ-CORP-2026-0000-CRM |
| **Épico** | `EPIC-0002` — Identidade e Multi-tenancy |
| **B-REQs atendidas** | B-REQ-01 |
| **Features** | 4 — `FEATURE-0002.0001` … `FEATURE-0002.0004` |
| **Prioridade** | Onda 1-Must (Fase 1) |
| **Origem** | [PRD](../../PRD.md) · [requisitos de negócio](../../prj-negocio/requisitos/requisitos-negocio.md) · [rastreabilidade](../rastreabilidade.md) |
| **Status** | ✅ Revisado (2026-12-04) |

## 1. Objetivo — `[Núcleo]`

- **Problema:** sem isolamento por organização e controle de acesso, não há como oferecer o CRM
  como SaaS nem proteger dados de clientes.
- **Solução:** autenticação OIDC (Keycloak auto-hospedado), contexto de tenant derivado do usuário
  autenticado, RBAC e testes de segregação.
- **Impacto:** base de segurança e confiança — pré-requisito de qualquer entrega de dados.

## 2. Personas de usuário — `[Enriquecimento]`

| Persona | Descrição | Necessidades neste épico |
|---|---|---|
| Administrador do tenant | Responsável pela organização no SaaS | Conceder/revogar papéis e garantir isolamento |
| Usuário do comercial | Operador do CRM no dia a dia | Autenticar uma vez e acessar apenas o próprio tenant |

## 3. Jornadas de alto nível — `[Enriquecimento]`

**Jornada 1 — Autenticar e entrar no tenant**
1. Usuário autentica no Keycloak (OIDC/PKCE).
2. Token retorna `tenant_id` e papéis.
3. API aplica o contexto do tenant em toda operação.
> 🏷️ Atende `B-REQ-01`

**Jornada 2 — Autorizar uma ação**
1. Usuário aciona uma ação protegida.
2. Backend valida a permissão no token.
3. Ação é executada ou bloqueada com 403.
> 🏷️ Atende `B-REQ-01`

## 4. Requisitos de negócio — `[Núcleo · opcional não-funcional]`

### Funcionais (alto nível)
- Autenticação OIDC e proteção de rotas.
- Contexto de tenant derivado do token, com filtro automático.
- RBAC por recurso/ação.
- RLS no banco e teste de cross-tenant.

### Não-funcionais / restrições (opcional)
- Isolamento em duas camadas (aplicação + banco) — ADR-002.
- Deny-by-default; RLS fail-closed; incidente cross-tenant zero.

## 5. Métricas de sucesso — `[Enriquecimento]`

| KPI | Meta |
|---|---|
| Incidentes de vazamento cross-tenant | 0 |
| Rotas de API protegidas | 100% |
| Respostas corretas de autorização (401/403) | 100% dos testes |

## 6. Valor de negócio — `[Enriquecimento · insumo do WSJF]`

| Critério | Avaliação | Justificativa |
|---|---|---|
| Valor de negócio | Crítico | Sem isolamento não há SaaS |
| Criticidade de tempo | Alto | Bloqueia todas as features de dados |
| Redução de risco / oportunidade | Crítico | Evita exposição de dados entre clientes |

## 7. Features derivadas — `[Núcleo]`

| Feature | Card | Stories |
|---|---|---|
| `FEATURE-0002.0001` — Autenticação OIDC | [card](../features/FEATURE-0002.0001-autenticacao-oidc.md) | [US-0001](../user-stories/US-FEAT-0002.0001-0001-realm-client-keycloak.md) · [US-0002](../user-stories/US-FEAT-0002.0001-0002-autenticacao-oidc-backend.md) |
| `FEATURE-0002.0002` — Contexto de tenant | [card](../features/FEATURE-0002.0002-contexto-tenant.md) | [US-0003](../user-stories/US-FEAT-0002.0002-0003-tenant-context-filtro.md) |
| `FEATURE-0002.0003` — RBAC | [card](../features/FEATURE-0002.0003-rbac.md) | [US-0005](../user-stories/US-FEAT-0002.0003-0005-rbac-recursos.md) |
| `FEATURE-0002.0004` — Segregação e testes | [card](../features/FEATURE-0002.0004-segregacao-multi-tenant.md) | [US-0004](../user-stories/US-FEAT-0002.0004-0004-rls-isolamento.md) |

## 8. Fora do escopo — `[Núcleo]`

- SSO unificado com os demais SaaS (Release 3 do portal — fora deste épico).
- Self-service de onboarding de tenants (Fase 4).

## 9. Decisões pendentes deste documento

1. ✅ Isolamento em **duas camadas**: Hibernate `@Filter` (aplicação) + RLS `SET LOCAL app.current_tenant` (banco) — [ADR-002](../../../../docs/tecnico/arquitetura/adrs/adr-002-multi-tenant-duas-camadas.md).
2. ✅ Matriz de papéis × recursos (RBAC) aprovada (2026-12-04) — [matriz](../../../../docs/tecnico/seguranca/rbac-matriz.md).

---

> 💡 **Rastreabilidade:** este card **aponta** para a [matriz de rastreabilidade](../rastreabilidade.md) — fonte única da cadeia B-REQ → épico → feature → story → sprint → release. Não duplicar a matriz aqui.
>
> 🔁 **Regra viva:** mudou o escopo do épico? Atualize este card + [rastreabilidade.md](../rastreabilidade.md) + [índice de épicos](README.md) + [backlog](../../../../docs/produto/backlog/BACKLOG-LIST.md) no mesmo passo.

**Fim do documento.**
