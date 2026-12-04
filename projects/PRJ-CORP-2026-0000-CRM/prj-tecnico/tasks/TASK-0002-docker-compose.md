# ⚙️ TASK-0002 — docker-compose (PostgreSQL + Keycloak)

| Campo | Valor |
|---|---|
| **Origem** | [ENABLER-0002 — Ambientes locais](../enablers/ENABLER-0002-ambientes-locais.md) |
| **Projeto** | Sociera by FBSO · PRJ-CORP-2026-0000-CRM |
| **Sprint** | [Sprint 1](../../prj-produto/sprints/sprint-0001-fundacao-multi-tenancy.md) |
| **Dono** | Lourival Louro |
| **Esforço** | 6h |
| **Depende de** | [TASK-0001](TASK-0001-estrutura-monorepo.md) |

## 1. Objetivo

Subir o ambiente local com PostgreSQL 17+ e Keycloak auto-hospedado.

## 2. O que implementar/entregar

- `docker-compose.yml` com PostgreSQL e Keycloak + healthcheck.
- Schema base (Flyway) e realm inicial de dev.

## 3. Critério de saída

- [x] `docker compose up` sobe os dois serviços com healthcheck verde.

## 4. Execução (log)

| Data | Ação/Comando | Resultado esperado | Resultado obtido |
|---|---|---|---|
| 2026-12-01 | `docker compose config` | YAML válido | ✅ |
| 2026-12-01 | `./mvnw install -DskipTests` | BUILD SUCCESS | ✅ |
| 2026-12-01 | `docker compose up -d && docker compose ps` | postgres + keycloak `healthy` | ✅ |
| 2026-12-01 | `./mvnw quarkus:dev -pl app` | Flyway V1/V2 + app em `:8080` | ✅ |

**Decisões/desvios:** **bancos separados** (Keycloak ≠ app) — o Flyway falhou com "non-empty schema public" porque o Keycloak escreveu no mesmo banco; corrigido com `keycloak` em banco próprio · `quarkus-rest` adicionado (o `quarkus.http.port` era ignorado sem HTTP).
**Atualização 2026-12-04 (ADR-007):** o app não migra mais no boot; o Flyway roda como
`sociera_migrator` via serviço `flyway` do compose. O runtime conecta como `sociera_app`.

## 5. Runbook

### 5.1 Validar (subir ambiente + Flyway)

```bash
cd infra
docker compose config                        # valida o YAML
docker compose up -d --wait postgres keycloak # sobe postgres + keycloak
docker compose run --rm flyway               # aplica migrations (Flyway CLI)
docker compose ps                            # espera os dois `healthy`

cd ../backend
./mvnw install -DskipTests                   # instala os módulos no ~/.m2
./mvnw quarkus:dev -pl app                   # sobe o app como sociera_app (não migra)

# conferir os schemas (outro terminal):
docker exec -it sociera-postgres psql -U sociera -d sociera -c '\dn'
docker exec -it sociera-postgres psql -U sociera -d sociera -c '\dt common.*'
```

### 5.2 Parar / resetar

```bash
docker compose down          # para (preserva o volume)
docker compose down -v       # reset total (apaga o volume)
```
