# ⚙️ TASK-0015 — Leads: fechar e publicar o contrato

| Campo | Valor |
|---|---|
| **Origem** | [US-FEAT-0009.0001-0007](../../prj-produto/user-stories/US-FEAT-0009.0001-0007-contrato-ingestao-leads.md) |
| **Projeto** | Sociera by FBSO · PRJ-CORP-2026-0000-CRM |
| **Sprint** | [Sprint 2](../../prj-produto/sprints/sprint-0002-rbac-parties-leads.md) |
| **Dono** | Thiago Daniel · PM/PO Marcela Bianco · Arquiteto Ricardo David |
| **Esforço** | 6h |
| **Depende de** | [TASK-0005](TASK-0005-login-oidc.md) · PENDENCY-0013 |

## 1. Objetivo

Fechar as decisões de schema/campos e publicar a **versão 1.0.0** do contrato de ingestão de leads,
destravando o `portal-fbso` (FEATURE-0006.0003).

## 2. O que implementar/entregar

- Revisar a proposta `0.3.0` → `1.0.0` ([openapi-ingestao-leads.yaml](../../../../docs/tecnico/arquitetura/integracoes/contratos/openapi-ingestao-leads.yaml)).
- Fechar schema do lead (contato, interesse, organização, mensagem, origem, consentimento).
- Atualizar a doc de integração e exemplos; validar com o portal.
- Publicar SDK/webhook (ou artefato equivalente) e registrar a aprovação.

## 3. Critério de saída

- [ ] Contrato `1.0.0` publicado e validado (OpenAPI 3.1).
- [ ] Schema 1:1 com o formulário do portal aprovado por PM/PO + Comercial.
- [ ] Segurança (OAuth2) e erros (RFC 9457) documentados.

## 4. Execução (log)

| Data | Ação/Comando | Resultado esperado | Resultado obtido |
|---|---|---|---|
| — | — | — | — (a preencher) |

**Decisões/desvios:** — (a preencher)

## 5. Runbook

### 5.1 Validar

```bash
# lint/validate do contrato (ferramenta do time)
npx @redocly/cli lint docs/tecnico/arquitetura/integracoes/contratos/openapi-ingestao-leads.yaml
```

### 5.2 Revisão

- Revisão conjunta Sociera × portal; registrar aprovação no card.
