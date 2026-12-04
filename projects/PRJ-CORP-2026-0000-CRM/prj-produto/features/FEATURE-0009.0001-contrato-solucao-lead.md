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
| **🔒 Travada por** | PENDENCY-0013 (schema/campos do lead + origem) |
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
| — (a numerar) | Contrato versionado: mudança breaking exige nova versão (SemVer). |
| — (a numerar) | Campos do lead e origem canônica — [PENDENCY-0013](../../pendencias.md). |

## 4. Fluxo

```mermaid
flowchart LR
    A["Proposta 0.3.0"] --> B["Revisão conjunta Sociera × portal"]
    B --> C{"Schema/campos acordados?"}
    C -->|"não"| B
    C -->|"sim"| D["Publica contrato 1.0.0"]
    D --> E["portal-fbso integra o envio"]
```

## 5. User stories desta feature

| ID | História | Critérios |
|---|---|---|
| [US-FEAT-0009.0001-0007](../user-stories/US-FEAT-0009.0001-0007-contrato-ingestao-leads.md) | Publicar o contrato de ingestão de leads | 3 AC |

## 6. Pendências resolvidas → hub

1. ✅ `PENDENCY-0007` — URL base (PRD/HML/DEV) e escopos `leads:read`/`leads:write` definidos → [hub](../../pendencias.md).

## 7. Critérios de aceite da feature (DoD)

- [ ] Contrato OpenAPI publicado com schema 1:1 com o formulário do portal.

## 8. Decisões pendentes deste documento

1. `[ ]` Campos exatos do lead e origem canônica — [PENDENCY-0013](../../pendencias.md).
