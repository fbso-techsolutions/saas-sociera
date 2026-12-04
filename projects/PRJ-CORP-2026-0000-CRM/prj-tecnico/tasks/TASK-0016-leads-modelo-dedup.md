# ⚙️ TASK-0016 — Leads: modelo, dedup e idempotência

| Campo | Valor |
|---|---|
| **Origem** | [US-FEAT-0009.0002-0008](../../prj-produto/user-stories/US-FEAT-0009.0002-0008-endpoint-ingestao-lead.md) |
| **Projeto** | Sociera by FBSO · PRJ-CORP-2026-0000-CRM |
| **Sprint** | [Sprint 2](../../prj-produto/sprints/sprint-0002-rbac-parties-leads.md) |
| **Dono** | Thiago Daniel |
| **Esforço** | 8h |
| **Depende de** | [TASK-0013](TASK-0013-parties-modelo-rls.md) · [TASK-0015](TASK-0015-contrato-ingestao-leads.md) |

## 1. Objetivo

Criar o modelo persistente de lead (Party + dados de aquisição) e as estruturas de idempotência e
deduplicação definidas no contrato.

## 2. O que implementar/entregar

- Migration Flyway com `parties.leads` (ou estrutura equivalente): `party_id`, `status`,
  `category`, `source`/`medium`/`campaign`, `consent`, timestamps.
- Tabela de idempotência (`lead_idempotency`: chave, hash SHA-256 do corpo canônico, resposta) por
  tenant, com expiração em **7 dias** e job de limpeza.
- Dedup por e-mail normalizado (trim/lowercase) via índice `(tenant_id, email)`; o lead duplicado
  cria novo registro **ligado à Party existente** (`status = ASSOCIATED`), sem 409.
- RLS nas tabelas novas + grants automáticos (ADR-007).
- Nota de desenho: role `LEAD` via `PartyRole` quando o EPIC-0004 entrar; no MVP o vínculo fica
  explícito na tabela de leads.

## 3. Critério de saída

- [ ] `flyway migrate` aplica o modelo e o runtime acessa as tabelas.
- [ ] Idempotência (retenção 7 dias) e dedup por e-mail suportados pelo schema (`BR-0015`/`BR-0016`).
- [ ] RLS fail-closed e cross-tenant bloqueado.

## 4. Execução (log)

| Data | Ação/Comando | Resultado esperado | Resultado obtido |
|---|---|---|---|
| — | — | — | — (a preencher) |

**Decisões/desvios:** — (a preencher)

## 5. Runbook

### 5.1 Validar

```bash
docker compose -f infra/docker-compose.yml run --rm flyway
docker compose -f infra/docker-compose.yml run --rm flyway info
docker exec -e PGPASSWORD=sociera_app sociera-postgres psql -U sociera_app -d sociera \
  -c "SELECT count(*) FROM parties.leads;"
```

### 5.2 Reset

```bash
docker compose -f infra/docker-compose.yml down -v
```
