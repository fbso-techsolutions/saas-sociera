# ✨ FEATURE-0009.0001 — Contrato de solução (ingestão de leads)

| Campo | Valor |
|---|---|
| **Projeto** | Sociera by FBSO · PRJ-CORP-2026-0000-CRM |
| **Épico** | [EPIC-0009 — Ingestão de Leads do Portal](../epicos/EPIC-0009-ingestao-leads-portal.md) |
| **B-REQ dona** | B-REQ-06 |
| **Prioridade** | Onda 1-Must (MVP) |
| **Requisitos** | B-REQ-06 |
| **Depende de** | FEATURE-0002.0001 (auth OIDC) |
| **Entra depois** | FEATURE-0009.0002 (endpoint) |
| **User stories** | [US-0007 — Contrato de ingestão](../user-stories/US-FEAT-0009.0001-0007-contrato-ingestao-leads.md) |
| **🔒 Travada por** | — (livre) |
| **Status** | 📝 Rascunho — Sprint 2 (2026-12-04) |

## 1. Objetivo de negócio

Definir o contrato de solução (OpenAPI + SDK + webhook) de ingestão de leads, desbloqueando a
Release 2 do `portal-fbso` (FEATURE-0006.0003).

## 2. Escopo

### Entra
- Contrato OpenAPI do recurso de ingestão de lead — [openapi-ingestao-leads.yaml](../../../../docs/tecnico/arquitetura/integracoes/contratos/openapi-ingestao-leads.yaml) + [doc de integração](../../../../docs/tecnico/arquitetura/integracoes/integracao-ingestao-leads.md).
- Schema do lead (contato, produto/interesse, origem `source`/`medium`/`campaign`).

### Frentes (cross-repo)

| Escopo Cross | Repo | Status |
|---|---|---|
| Portal → Sociera: envio de lead | [portal-fbso](https://github.com/fbso-techsolutions/portal-fbso) (FEATURE-0006.0003) | a iniciar |

### Fora (nesta feature)
- Endpoint de ingestão implementado → FEATURE-0009.0002.
- Outbound/marketing → fora do CRM.

## 3. Regras de negócio

| ID | Regra |
|---|---|
| BR-0001 | Toda rota de API exige token OIDC válido, exceto healthcheck. |
| BR-0002 | O tenant é sempre derivado do token autenticado — nunca de parâmetro do cliente. |
| BR-0010 | Contrato versionado: mudança breaking exige nova versão (SemVer). |
| BR-0011 | Schema do lead `1.0.0`: `contact`/`interest`/`privacy` obrigatórios; `organization`/`message`/`acquisition` opcionais — [contrato](../../../../docs/tecnico/arquitetura/integracoes/contratos/openapi-ingestao-leads.yaml). |
| BR-0012 | `source`/`medium`/`campaign` são texto livre normalizado (trim/lowercase); catálogo de referência não bloqueia campanha nova — [integração §9](../../../../docs/tecnico/arquitetura/integracoes/integracao-ingestao-leads.md). |

## 4. Fluxo

```mermaid
flowchart LR
    A["Contrato 1.0.0 (schema congelado)"] --> B["Validação conjunta Sociera × portal"]
    B --> C{"Integração OK?"}
    C -->|"não"| B
    C -->|"sim"| D["portal-fbso integra o envio"]
```

## 5. User stories desta feature

| ID | História | Critérios |
|---|---|---|
| [US-FEAT-0009.0001-0007](../user-stories/US-FEAT-0009.0001-0007-contrato-ingestao-leads.md) | Publicar o contrato de ingestão de leads | 3 AC |

## 6. Pendências resolvidas → hub

1. ✅ `PENDENCY-0007` — URL base (PRD/HML/DEV) e escopos `leads:read`/`leads:write` definidos → [hub](../../pendencias.md).
2. ✅ `PENDENCY-0013` — schema do lead congelado em `1.0.0` e origem como texto livre normalizado → [hub](../../pendencias.md).

## 7. Critérios de aceite da feature (DoD)

- [ ] Contrato OpenAPI publicado com schema 1:1 com o formulário do portal.

## 8. Decisões pendentes deste documento

1. ✅ Schema do lead e origem aprovados (2026-12-04) — [contrato](../../../../docs/tecnico/arquitetura/integracoes/contratos/openapi-ingestao-leads.yaml).
