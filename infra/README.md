# 🐳 Infra — ambiente local (docker-compose)

> PostgreSQL 17 + Keycloak auto-hospedado. MVP em Docker Compose; alvo SaaS = K8s + ArgoCD + Helm.

## Serviços

| Serviço | Imagem | Porta (host) | Credenciais |
|---|---|---|---|
| postgres | `postgres:17-alpine` | 5432 | db `sociera` (app) + db `keycloak` (Keycloak) · user `sociera` · senha `sociera` |
| keycloak | `quay.io/keycloak/keycloak:26.1` | 8180 (→ 8080) | admin `admin`/`admin` · realm `sociera` |

## Fluxo

```bash
docker compose up -d      # sobe PostgreSQL + Keycloak (healthcheck verde)
docker compose ps         # status + health de cada serviço
docker compose down       # para (preserva o volume pgdata)
docker compose down -v    # reset total (apaga o volume — recria do zero)
```

- Keycloak admin console: <http://localhost:8180> (realm `sociera` importado de `keycloak/realm-export.json`).
- PostgreSQL: `jdbc:postgresql://localhost:5432/sociera`.

## Backend

O backend conecta via `jdbc:postgresql://localhost:5432/sociera` e roda o **Flyway** (`db/migration`)
na subida — o schema base (7 schemas + `common.outbox_events`) é criado automaticamente.

## Keycloak (realm versionado)

`keycloak/realm-export.json` é a **fonte de verdade** do realm (config como código — TASK-0004):

- **Realm:** `sociera`.
- **Client:** `sociera-web` — SPA pública, authorization code + PKCE, redirect `http://localhost:5173/*`.
- **Claim:** `tenant_id` (UUID) injetada no token via mapper de atributo de usuário (scope `tenant`) — base do isolamento multi-tenant (BR-0002 · ADR-002).

**Issuer / discovery:**
```bash
curl http://localhost:8180/realms/sociera/.well-known/openid-configuration
```

> ⚠️ O realm é importado **somente no primeiro boot** (banco vazio). Após mudar o `realm-export.json`,
> rode `docker compose down -v && docker compose up -d` para reaplicar.

## Observações

- **Versão do Keycloak:** `26.1` (ajuste se precisar de outra).
- **Healthcheck do Keycloak:** checa a porta de gestão `9000` (`KC_HEALTH_ENABLED=true` +
  `/health/ready`). Se o container não reportar `healthy`, confirme que a imagem tem `/bin/bash`
  (para o `/dev/tcp`) ou troque por um check HTTP com `curl`/`wget`.
