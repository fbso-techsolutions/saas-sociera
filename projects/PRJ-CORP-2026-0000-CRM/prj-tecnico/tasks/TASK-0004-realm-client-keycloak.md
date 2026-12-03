# ⚙️ TASK-0004 — Realm + client Keycloak (config como código)

| Campo | Valor |
|---|---|
| **Origem** | [US-FEAT-0002.0001-0001 — Realm + client](../../prj-produto/user-stories/US-FEAT-0002.0001-0001-realm-client-keycloak.md) |
| **Projeto** | Sociera by FBSO · PRJ-CORP-2026-0000-CRM |
| **Sprint** | [Sprint 1](../../prj-produto/sprints/sprint-0001-fundacao-multi-tenancy.md) |
| **Dono** | Romeu Augusto |
| **Esforço** | 6h |
| **Depende de** | [TASK-0002](TASK-0002-docker-compose.md) |

## 1. Objetivo

Provisionar realm e client do Keycloak de forma versionada (config como código).

## 2. O que implementar/entregar

- Script/export do realm (realm + client + issuer).
- Aplicação reproduzível no ambiente local.

## 3. Critério de saída

- [x] Realm/client recriados idênticos após `down` + reapply.

## 4. Execução (log)

| Data | Ação/Comando | Resultado esperado | Resultado obtido |
|---|---|---|---|
| 2026-12-02 | `python3 -m json.tool realm-export.json` | JSON válido | ✅ |
| 2026-12-02 | `docker compose down -v && up -d` | realm reimportado | ✅ `healthy` |
| 2026-12-02 | `curl .../realms/sociera/.well-known/openid-configuration` | issuer responde | ✅ |
| 2026-12-02 | (admin console) Clients → `sociera-web` | client existe | ✅ |

**Decisões/desvios:** `defaultClientScopes: ["tenant"]` (os scopes padrão `profile`/`email`/etc. não são auto-criados num `realm-export.json` mínimo — irrelevante p/ o MVP).

## 5. Runbook

### 5.1 Validar (reimportar realm + issuer)

```bash
cd infra
python3 -m json.tool keycloak/realm-export.json   # valida o JSON
docker compose down -v && docker compose up -d    # reimporta o realm (só no 1º boot)
curl -s http://localhost:8180/realms/sociera/.well-known/openid-configuration | jq .issuer
```

> O realm é importado **somente no primeiro boot** (banco vazio) — após mudar o `realm-export.json`,
> rode `down -v` + `up` para reaplicar.
