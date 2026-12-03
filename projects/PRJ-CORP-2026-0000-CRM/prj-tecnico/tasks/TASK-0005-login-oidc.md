# ⚙️ TASK-0005 — Login OIDC no backend

| Campo | Valor |
|---|---|
| **Origem** | [US-FEAT-0002.0001-0002 — Auth OIDC](../../prj-produto/user-stories/US-FEAT-0002.0001-0002-autenticacao-oidc-backend.md) |
| **Projeto** | Sociera by FBSO · PRJ-CORP-2026-0000-CRM |
| **Sprint** | [Sprint 1](../../prj-produto/sprints/sprint-0001-fundacao-multi-tenancy.md) |
| **Dono** | Thiago Daniel |
| **Esforço** | 8h |
| **Depende de** | [TASK-0004](TASK-0004-realm-client-keycloak.md) |

## 1. Objetivo

Integrar a dependência OIDC no backend e validar o token JWT nas requisições.

## 2. O que implementar/entregar

- Dependência OIDC (Quarkus) + endpoint de login/issuer.
- Validação de assinatura/expiração do JWT.

## 3. Critério de saída

- [x] Token válido → 200; sem token → 401.

## 4. Execução (log)

| Data | Ação/Comando | Resultado esperado | Resultado obtido |
|---|---|---|---|
| 2026-12-02 | + `quarkus-oidc` + `quarkus-rest-jackson` no pom | build compila | ✅ BUILD SUCCESS |
| 2026-12-02 | `./mvnw install -DskipTests` | BUILD SUCCESS | ✅ |
| 2026-12-02 | `docker compose down -v && up -d` | realm reimportado (usuário `dev`) | ✅ `healthy` |
| 2026-12-02 | `curl /api/me` sem token | 401 | ✅ 401 |
| 2026-12-02 | `curl -H "Authorization: Bearer $TOKEN" /api/me` | 200 + `sub` + `tenant_id` | ✅ 200 · `tenant_id` UUID |
| 2026-12-02 | `curl /api/me` token inválido | 401 | ✅ 401 |

**Decisões/desvios:** `jwt.getSubject()` retornava `null` → troquei por `jwt.getClaim("sub")` · `quarkus-rest-jackson` (aviso de JSON sem serialização) · `directAccessGrantsEnabled: true` + usuário `dev` (só p/ teste local).

## 5. Runbook

### 5.1 Validar (reproduzir a validação)

Pré-requisitos: Keycloak + PostgreSQL no ar (`docker compose up -d`) e backend rodando
(`./mvnw quarkus:dev -pl app`).

1. **Pegar um token** (password grant, usuário `dev`):
   ```bash
   TOKEN=$(curl -s -X POST "http://localhost:8180/realms/sociera/protocol/openid-connect/token" \
     -d "grant_type=password&client_id=sociera-web&username=dev&password=dev123" \
     | jq -r .access_token)
   ```

2. **Sem token → 401:**
   ```bash
   curl -s -o /dev/null -w "%{http_code}\n" http://localhost:8080/api/me
   ```

3. **Com token → 200 + `sub` + `tenant_id`:**
   ```bash
   curl -s -H "Authorization: Bearer $TOKEN" http://localhost:8080/api/me | jq .
   ```

4. **Token inválido → 401:**
   ```bash
   curl -s -o /dev/null -w "%{http_code}\n" -H "Authorization: Bearer invalido" http://localhost:8080/api/me
   ```

### 5.2 Parar o ambiente

```bash
docker compose down          # para (preserva o volume)
docker compose down -v       # reset total (opcional)
```
