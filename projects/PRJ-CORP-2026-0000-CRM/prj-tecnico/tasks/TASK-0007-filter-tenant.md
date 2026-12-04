# ⚙️ TASK-0007 — Filtro de tenant (Hibernate @Filter)

| Campo | Valor |
|---|---|
| **Origem** | [US-FEAT-0002.0002-0003 — Tenant context](../../prj-produto/user-stories/US-FEAT-0002.0002-0003-tenant-context-filtro.md) |
| **Projeto** | Sociera by FBSO · PRJ-CORP-2026-0000-CRM |
| **Sprint** | [Sprint 1](../../prj-produto/sprints/sprint-0001-fundacao-multi-tenancy.md) |
| **Dono** | Thiago Daniel |
| **Esforço** | 8h |
| **Depende de** | [TASK-0005](TASK-0005-login-oidc.md) |

## 1. Objetivo

Derivar `tenant_id` do token e aplicar filtro automático em toda query.

## 2. O que implementar/entregar

- Resolução do tenant a partir do token JWT.
- `@FilterDef`/`@Filter` no Panache para as entidades multitenant.

## 3. Critério de saída

- [x] Consulta de entidade retorna só dados do tenant do usuário autenticado.

## 4. Execução (log)

| Data | Ação/Comando | Resultado esperado | Resultado obtido |
|---|---|---|---|
| 2026-12-03 | + `quarkus-hibernate-orm-panache` (app/common) + `quarkus-junit` (test) + `quarkus.index-dependency.common` | build compila | ✅ BUILD SUCCESS |
| 2026-12-03 | `TenantContext` (`@RequestScoped`, claim `tenant_id`) + `TenantFilterRequestFilter` (enable automático) | tenant derivado do JWT | ✅ |
| 2026-12-03 | `OutboxEvent` + `@FilterDef`/`@Filter` (`tenantFilter`) | filtro nas queries de entidade | ✅ |
| 2026-12-03 | `TenantFilterTest` (`@QuarkusTest`): 2 tenants → query só do tenant atual | cross-tenant = 0 | ✅ TEST PASSED |
| 2026-12-03 | verificação manual (endpoint temporário `/api/debug/outbox`) | só tenant do token | ✅ só `1111...` |

**Decisões/desvios:** `OutboxEvent` como entidade de prova (única tabela multitenant existente). `@FilterDef` com `type=UUID.class` (Hibernate 6). O filtro cobre queries de entidade (HQL/JPQL/Panache); query nativa é coberta pela RLS (TASK-0008, camada de banco).

## 5. Runbook

### 5.1 Validar (reproduzir a validação)

Pré-requisitos: Keycloak + PostgreSQL no ar (`docker compose up -d`).

```bash
cd backend
# `-am` reconstrói o módulo `common` (onde vivem as entidades); o
# `-Dsurefire.failIfNoSpecifiedTests=false` evita falhar nos módulos sem esse teste.
./mvnw -B -pl app -am test -Dtest=TenantFilterTest -Dsurefire.failIfNoSpecifiedTests=false
```

Manual (opcional): inserir eventos de 2 tenants em `common.outbox_events` e consultar com o token de
um deles — o `tenantFilter` esconde o outro.
