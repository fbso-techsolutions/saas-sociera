# ⚙️ TASK-0014 — Parties: CRUD REST e validação

| Campo | Valor |
|---|---|
| **Origem** | [US-FEAT-0003.0001-0006](../../prj-produto/user-stories/US-FEAT-0003.0001-0006-cadastro-parties.md) |
| **Projeto** | Sociera by FBSO · PRJ-CORP-2026-0000-CRM |
| **Sprint** | [Sprint 2](../../prj-produto/sprints/sprint-0002-rbac-parties-leads.md) |
| **Dono** | Thiago Daniel · apoio Patricia Varra (QA) |
| **Esforço** | 8h |
| **Depende de** | [TASK-0013](TASK-0013-parties-modelo-rls.md) · [TASK-0012](TASK-0012-rbac-autorizacao.md) |

## 1. Objetivo

Expor o CRUD de Parties com validação, autorização e isolamento por tenant.

## 2. O que implementar/entregar

- `POST /api/parties`, `GET /api/parties`, `GET /api/parties/{id}`, `PUT /api/parties/{id}`.
- DTOs + validação (tipo, nome, CPF/CNPJ com dígitos verificadores, e-mail).
- Regras: 404 para Party de outro tenant; 409 `PARTY_TAX_ID_DUPLICATED` para identificador fiscal
  duplicado entre registros ativos do tenant (`BR-0009`).
- Testes de integração: CRUD feliz, cross-tenant e duplicidade.

## 3. Critério de saída

- [ ] CRUD funcional com 2xx/4xx conforme os ACs.
- [ ] Cross-tenant retorna 404/vazio.
- [ ] Duplicidade fiscal no tenant retorna 409.
- [ ] Testes verdes no CI.

## 4. Execução (log)

| Data | Ação/Comando | Resultado esperado | Resultado obtido |
|---|---|---|---|
| — | — | — | — (a preencher) |

**Decisões/desvios:** — (a preencher)

## 5. Runbook

### 5.1 Validar

```bash
cd backend
./mvnw -B -pl app -am test -Dtest='*Party*' -Dsurefire.failIfNoSpecifiedTests=false
```

### 5.2 Manual

```bash
curl -i -H "Authorization: Bearer $TOKEN" -H "Content-Type: application/json" \
  -d '{"partyType":"INDIVIDUAL","name":"Maria","taxId":"12345678909","email":"maria@ex.com"}' \
  http://localhost:8080/api/parties
```
