# ⚙️ TASK-0012 — RBAC: autorização por recurso/ação

| Campo | Valor |
|---|---|
| **Origem** | [US-FEAT-0002.0003-0005](../../prj-produto/user-stories/US-FEAT-0002.0003-0005-rbac-recursos.md) |
| **Projeto** | Sociera by FBSO · PRJ-CORP-2026-0000-CRM |
| **Sprint** | [Sprint 2](../../prj-produto/sprints/sprint-0002-rbac-parties-leads.md) |
| **Dono** | Thiago Daniel |
| **Esforço** | 8h |
| **Depende de** | [TASK-0011](TASK-0011-rbac-keycloak.md) · [TASK-0006](TASK-0006-protecao-rotas.md) |

## 1. Objetivo

Aplicar a matriz de papéis × recursos no backend, negando por padrão e retornando **403** para
ações não permitidas.

## 2. O que implementar/entregar

- Mapeamento recurso/ação → permissão (ex.: `@RolesAllowed` ou policy dedicada).
- Deny-by-default para rotas novas (sem permissão declarada = bloqueado).
- Handler de erro 403 (RFC 9457) sem vazar detalhes.
- Testes: 200 com permissão, 403 sem permissão, nada persistido no 403.

## 3. Critério de saída

- [ ] Ação protegida retorna 403 para usuário sem permissão.
- [ ] Ação permitida retorna 2xx e persiste.
- [ ] Testes de autorização verdes no CI.

## 4. Execução (log)

| Data | Ação/Comando | Resultado esperado | Resultado obtido |
|---|---|---|---|
| — | — | — | — (a preencher) |

**Decisões/desvios:** — (a preencher)

## 5. Runbook

### 5.1 Validar

```bash
cd backend
./mvnw -B -pl app -am test -Dtest='*Rbac*' -Dsurefire.failIfNoSpecifiedTests=false
```

### 5.2 Manual

```bash
# com token sem a permissão → 403
curl -i -H "Authorization: Bearer $TOKEN_SEM_PERMISSAO" \
  -H "Content-Type: application/json" -d '{}' \
  http://localhost:8080/api/parties
```
