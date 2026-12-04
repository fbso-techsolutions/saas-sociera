# ⚙️ TASK-0009 — Teste de isolamento entre tenants

| Campo | Valor |
|---|---|
| **Origem** | [US-FEAT-0002.0004-0004 — RLS + isolamento](../../prj-produto/user-stories/US-FEAT-0002.0004-0004-rls-isolamento.md) |
| **Projeto** | Sociera by FBSO · PRJ-CORP-2026-0000-CRM |
| **Sprint** | [Sprint 1](../../prj-produto/sprints/sprint-0001-fundacao-multi-tenancy.md) |
| **Dono** | Patricia Varra |
| **Esforço** | 4h |
| **Depende de** | [TASK-0008](TASK-0008-rls.md) |

## 1. Objetivo

Provar, por teste automatizado, que um tenant não acessa dados de outro.

## 2. O que implementar/entregar

- Teste de integração cross-tenant (tenant A tenta ler/escrever B).

## 3. Critério de saída

- [x] Teste falha o acesso cruzado e a suíte roda verde no CI.

## 4. Execução (log)

| Data | Ação/Comando | Resultado esperado | Resultado obtido |
|---|---|---|---|
| 2026-12-03 | `TenantRlsTest` (`@QuarkusTest`, raw JDBC): seed A+B como superuser; asserções como `sociera_app` | fail-closed (0 linhas) + cross-tenant (só A) | ✅ TEST PASSED |

**Decisões/desvios:** o seed/limpeza roda como superuser (`sociera`); as asserções rodam com `SET LOCAL ROLE sociera_app` para cair sob a RLS. O teste é a prova dos 3 cenários Gherkin da story.
**Atualização 2026-12-04 (ADR-007):** o seed passou a usar `sociera_migrator` (BYPASSRLS); as
asserções continuam como `sociera_app` e agora provam também `usesuper=false`/`usebypassrls=false`.

## 5. Runbook

### 5.1 Validar (reproduzir a validação)

Pré-requisitos: PostgreSQL no ar e migrations aplicadas pelo Flyway CLI (ADR-007).

```bash
# na raiz do repo
docker compose -f infra/docker-compose.yml up -d --wait postgres keycloak
docker compose -f infra/docker-compose.yml run --rm flyway

cd backend
./mvnw -B -pl app -am test -Dtest=TenantRlsTest -Dsurefire.failIfNoSpecifiedTests=false
```
