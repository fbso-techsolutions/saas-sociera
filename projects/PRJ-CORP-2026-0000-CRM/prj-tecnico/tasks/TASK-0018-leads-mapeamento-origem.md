# ⚙️ TASK-0018 — Leads: mapeamento de campos e origem

| Campo | Valor |
|---|---|
| **Origem** | [US-FEAT-0009.0003-0009](../../prj-produto/user-stories/US-FEAT-0009.0003-0009-mapeamento-campos-origem.md) |
| **Projeto** | Sociera by FBSO · PRJ-CORP-2026-0000-CRM |
| **Sprint** | [Sprint 2](../../prj-produto/sprints/sprint-0002-rbac-parties-leads.md) (stretch) |
| **Dono** | Thiago Daniel · PM/PO Marcela Bianco |
| **Esforço** | 6h |
| **Depende de** | [TASK-0017](TASK-0017-leads-endpoint-idempotencia.md) |

## 1. Objetivo

Mapear os campos do formulário do portal para o schema do lead e persistir a origem de aquisição
(`source`/`medium`/`campaign`) com valores canônicos.

## 2. O que implementar/entregar

- `LeadMapper` 1:1 (contato, interesse, organização, mensagem).
- Normalização de `source`/`medium`/`campaign` (trim/lowercase) e catálogo de referência
  (não bloqueia campanha nova) — `BR-0012`.
- Persistência da origem e do aviso de privacidade no lead — `BR-0014`.
- Testes de mapeamento e de consentimento inválido (400).

## 3. Critério de saída

- [ ] Campos mapeados sem perda para o schema do lead.
- [ ] `source`/`medium`/`campaign` persistidos e normalizados; catálogo de referência aplicado a relatórios.
- [ ] Aviso de privacidade inválido retorna 400 e não persiste.

## 4. Execução (log)

| Data | Ação/Comando | Resultado esperado | Resultado obtido |
|---|---|---|---|
| — | — | — | — (a preencher) |

**Decisões/desvios:** — (a preencher)

## 5. Runbook

### 5.1 Validar

```bash
cd backend
./mvnw -B -pl app -am test -Dtest='*LeadMapper*' -Dsurefire.failIfNoSpecifiedTests=false
```

### 5.2 Manual

```bash
curl -i -X POST http://localhost:8080/v1/leads \
  -H "Authorization: Bearer $TOKEN" -H "Content-Type: application/json" \
  -H "Idempotency-Key: $(uuidgen)" \
  -d '{"contact":{"name":"Ana","email":"ana@ex.com"},"interest":{"category":"SAAS"},"acquisition":{"source":"google","medium":"cpc","campaign":"lancamento"},"privacy":{"consent":true,"version":"1.0","timestamp":"2026-12-04T12:00:00Z"}}'
```
