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
- **RLS**: `tenant_id UUID` (claim Keycloak), variável `app.current_tenant_id`, política PERMISSIVE, `SET LOCAL`.

## Build / run

```bash
sdk env                    # ativa JDK Mandrel 25.0.4.1 (.sdkmanrc)
cd backend
./mvnw -B compile          # compila todos os módulos
./mvnw -B quarkus:dev -pl app  # sobe o app em dev (módulo de composição)
```

> ✅ O Maven Wrapper (`./mvnw`) está commitado (gerado pelo `quarkus create`) — baixa o Maven
> automaticamente na 1ª execução. **Não** é preciso ter Maven global instalado.

> 🔁 **CLI × plataforma são independentes.** A versão do binário `quarkus` (3.40.1.1) não manda no
> build: a fonte de verdade da versão do framework é `quarkus.platform.version` no `pom.xml` (4.0.1).
> Use sempre o wrapper (`./mvnw`) para build/dev/test — ele usa o quarkus-maven-plugin **4.0.1** do
> pom. A CLI fica só para `quarkus create` (que lê o registry, não o binário). Evite
> `quarkus ext add` (único comando sensível à versão da CLI); adicione extensões direto no `pom.xml`.
