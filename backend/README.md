# ⚙️ Backend — Sociera (monólito modular)

> Java 25.0.4.1 (Mandrel) + Quarkus 4 · PostgreSQL 17+ (RLS) · Flyway. Decisões de modularização:
> [ADR-005](../docs/tecnico/arquitetura/adrs/adr-005-modularizacao-backend.md).

## Módulos

| Módulo | Schema PG | Papel | Status |
|---|---|---|---|
| [common](common) | `common` (outbox) | kernel técnico + Outbox (`outbox_events`) | ✅ |
| [iam](iam) | `iam` | tenants/memberships (users/roles no Keycloak) | ✅ |
| [parties](parties) | `parties` | Party, PartyRole, Relationship | ✅ |
| [pipeline](pipeline) | `pipeline` | pipelines, stages, deals, deal_stage_history | ✅ |
| [activities](activities) | `activities` | tarefas/interações (timeline) | ✅ |
| [audit](audit) | `audit` | `audit_log` (compliance) | ✅ |
| [automation](automation) | `automation` | regras/webhooks | 🕓 Fase 2 |
| [app](app) | — | composição + entrypoint + Flyway | ✅ |

## Regras de fronteira (ADR-005)

- **FK** só dentro do módulo; entre módulos = **UUID sem FK** (validação via contrato `api`).
- **Contratos** públicos em pacote `api` (interface + record/DTO); eventos via Outbox (`outbox_events`, sem broker).
- **RLS**: `tenant_id UUID` (claim Keycloak), variável `app.current_tenant`, política PERMISSIVE, `SET LOCAL`.
  Escritas multitenant passam por beans `@Transactional @TenantAware` (ex.: `OutboxWriter`).

## Build / run

```bash
sdk env                    # ativa JDK Mandrel 25.0.4.1 (.sdkmanrc)
cd backend
./mvnw -B compile          # compila todos os módulos
./mvnw -B install          # instala os módulos (o dev mode usa o artefato local)
./mvnw -B quarkus:dev -pl app  # sobe o app em dev (módulo de composição)
```

### Banco e migrations (ADR-007)

O serviço conecta como **`sociera_app`** (`NOSUPERUSER`, `NOBYPASSRLS`, sem DDL) e **não
migra** (`quarkus.flyway.migrate-at-start=false`). As migrations são aplicadas pelo **Flyway
CLI** como `sociera_migrator`:

```bash
# na raiz do repo, com a infra no ar
docker compose -f infra/docker-compose.yml up -d --wait postgres keycloak
docker compose -f infra/docker-compose.yml run --rm flyway
```

O `validate-at-start=true` só valida o histórico (leitura) e falha cedo se o banco estiver
atrás do build. Em testes, o datasource usa o `sociera_migrator` para seed; as asserções de RLS
trocam para `sociera_app` com `SET LOCAL ROLE`.

> ✅ O Maven Wrapper (`./mvnw`) está commitado (gerado pelo `quarkus create`) — baixa o Maven
> automaticamente na 1ª execução. **Não** é preciso ter Maven global instalado.

> 🔁 **CLI × plataforma são independentes.** A versão do binário `quarkus` (3.40.1.1) não manda no
> build: a fonte de verdade da versão do framework é `quarkus.platform.version` no `pom.xml` (4.0.1).
> Use sempre o wrapper (`./mvnw`) para build/dev/test — ele usa o quarkus-maven-plugin **4.0.1** do
> pom. A CLI fica só para `quarkus create` (que lê o registry, não o binário). Evite
> `quarkus ext add` (único comando sensível à versão da CLI); adicione extensões direto no `pom.xml`.
