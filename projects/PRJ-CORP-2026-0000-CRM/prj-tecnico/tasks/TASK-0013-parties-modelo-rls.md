# ⚙️ TASK-0013 — Parties: modelo, RLS e índices

| Campo | Valor |
|---|---|
| **Origem** | [US-FEAT-0003.0001-0006](../../prj-produto/user-stories/US-FEAT-0003.0001-0006-cadastro-parties.md) |
| **Projeto** | Sociera by FBSO · PRJ-CORP-2026-0000-CRM |
| **Sprint** | [Sprint 2](../../prj-produto/sprints/sprint-0002-rbac-parties-leads.md) |
| **Dono** | Thiago Daniel |
| **Esforço** | 8h |
| **Depende de** | [TASK-0008](TASK-0008-rls.md) · [TASK-0010](TASK-0010-migracao-flyway-papeis.md) |

## 1. Objetivo

Criar o modelo persistente de `Party` no schema `parties`, com RLS e índices adequados ao
isolamento por tenant.

## 2. O que implementar/entregar

- Migration Flyway (próxima versão após V4) com a tabela `parties.parties`:
  `id`, `tenant_id`, `party_type` (`INDIVIDUAL`/`ORGANIZATION`), `name`, `tax_id`, `email`,
  `phone`, timestamps e `deleted_at` (exclusão lógica, se aprovada).
- `ENABLE`/`FORCE ROW LEVEL SECURITY` + policy por `app.current_tenant`.
- Índices: `(tenant_id, tax_id)` único parcial (`tax_id IS NOT NULL AND deleted_at IS NULL`) e
  `(tenant_id, email)` — `BR-0009` ([domain.md](../../../../docs/tecnico/domain.md)).
- Grants do runtime via default privileges (V4) — validar que a tabela nova nasce acessível.

## 3. Critério de saída

- [ ] `flyway migrate` aplica a migration e `sociera_app` lê/escreve a tabela.
- [ ] Sem `app.current_tenant`, SELECT retorna 0 e INSERT é negado.
- [ ] Cross-tenant bloqueado por teste.

## 4. Execução (log)

| Data | Ação/Comando | Resultado esperado | Resultado obtido |
|---|---|---|---|
| — | — | — | — (a preencher) |

**Decisões/desvios:** — (a preencher)

## 5. Runbook

### 5.1 Validar

```bash
docker compose -f infra/docker-compose.yml up -d --wait postgres keycloak
docker compose -f infra/docker-compose.yml run --rm flyway
docker compose -f infra/docker-compose.yml run --rm flyway info

docker exec -e PGPASSWORD=sociera_app sociera-postgres psql -U sociera_app -d sociera \
  -c "SELECT count(*) FROM parties.parties;"
```

### 5.2 Reset

```bash
docker compose -f infra/docker-compose.yml down -v
```
