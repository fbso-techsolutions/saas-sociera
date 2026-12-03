# ⚙️ TASK-0006 — Proteção de rotas (401)

| Campo | Valor |
|---|---|
| **Origem** | [US-FEAT-0002.0001-0002 — Auth OIDC](../../prj-produto/user-stories/US-FEAT-0002.0001-0002-autenticacao-oidc-backend.md) |
| **Projeto** | Sociera by FBSO · PRJ-CORP-2026-0000-CRM |
| **Sprint** | [Sprint 1](../../prj-produto/sprints/sprint-0001-fundacao-multi-tenancy.md) |
| **Dono** | Thiago Daniel |
| **Esforço** | 4h |
| **Depende de** | [TASK-0005](TASK-0005-login-oidc.md) |

## 1. Objetivo

Proteger as rotas de API contra acesso não autenticado.

## 2. O que implementar/entregar

- Config de segurança: rotas protegidas por padrão, healthcheck liberado.

## 3. Critério de saída

- [x] Requisição sem token → 401; com token válido → 200.

## 4. Execução (log)

| Data | Ação/Comando | Resultado esperado | Resultado obtido |
|---|---|---|---|
| 2026-12-03 | + `quarkus-smallrye-health` no pom do `app` | build compila | ✅ BUILD SUCCESS |
| 2026-12-03 | `application.properties`: deny-by-default (`default.policy=deny`) + health permit (`/q/health`) | rotas protegidas por padrão | ✅ |
| 2026-12-03 | `curl /q/health` sem token | 200 | ✅ 200 (DB check UP) |
| 2026-12-03 | `curl /api/me` sem token | 401 | ✅ 401 |
| 2026-12-03 | `curl -H "Authorization: Bearer $TOKEN" /api/me` | 200 | ✅ 200 · `tenant_id` |
| 2026-12-03 | `curl /api/me` token inválido | 401 | ✅ 401 |

**Decisões/desvios:** deny-by-default (`quarkus.http.auth.permission.default.policy=deny`) em vez de só listar `/api/*` — rotas futuras já nascem protegidas (BR-0001). Health liberado em `/q/health` + `/q/health/*`.

## 5. Runbook

### 5.1 Validar (reproduzir a validação)

Pré-requisitos: Keycloak + PostgreSQL no ar (`docker compose up -d`) e backend rodando (`./mvnw quarkus:dev -pl app`).

1. **Healthcheck liberado (sem token):**
   ```bash
   curl -s http://localhost:8080/q/health | jq .
   ```

2. **Rota protegida sem token → 401:**
   ```bash
   curl -s -o /dev/null -w "%{http_code}\n" http://localhost:8080/api/me
   ```

3. **Com token → 200:**
   ```bash
   TOKEN=$(curl -s -X POST "http://localhost:8180/realms/sociera/protocol/openid-connect/token" \
     -d "grant_type=password&client_id=sociera-web&username=dev&password=dev123" | jq -r .access_token)
   curl -s -H "Authorization: Bearer $TOKEN" http://localhost:8080/api/me | jq .
   ```

4. **Token inválido → 401:**
   ```bash
   curl -s -o /dev/null -w "%{http_code}\n" -H "Authorization: Bearer invalido" http://localhost:8080/api/me
   ```
