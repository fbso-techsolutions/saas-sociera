# ✨ FEATURE-0009.0003 — Mapeamento de campos e origem

| Campo | Valor |
|---|---|
| **Projeto** | Sociera by FBSO · PRJ-CORP-2026-0000-CRM |
| **Épico** | [EPIC-0009 — Ingestão de Leads do Portal](../epicos/EPIC-0009-ingestao-leads-portal.md) |
| **B-REQ dona** | B-REQ-06 |
| **Prioridade** | Onda 1-Must (MVP) |
| **Requisitos** | B-REQ-06 |
| **Depende de** | FEATURE-0009.0002 (endpoint) |
| **Entra depois** | — |
| **User stories** | [US-0009 — Mapeamento de campos/origem](../user-stories/US-FEAT-0009.0003-0009-mapeamento-campos-origem.md) |
| **🔒 Travada por** | — (livre) |
| **Status** | 📝 Rascunho — Sprint 2 (stretch — 2026-12-04) |

## 1. Objetivo de negócio

Mapear os campos do formulário do portal para o schema do lead, preservando a origem de aquisição
(`source`/`medium`/`campaign`) no registro.

## 2. Escopo

### Entra
- Mapeamento 1:1 dos campos (contato, produto/interesse, origem).
- Persistência da origem de aquisição no lead.

### Fora (nesta feature)
- Analytics/GA4 → portal-fbso (FEATURE-0006.0001).

## 3. Regras de negócio

| ID | Regra |
|---|---|
| BR-0002 | O tenant é sempre derivado do token autenticado — nunca de parâmetro do cliente. |
| BR-0013 | Campos do formulário mapeados 1:1 para o schema `1.0.0` do lead — [contrato](../../../../docs/tecnico/arquitetura/integracoes/contratos/openapi-ingestao-leads.yaml). |
| BR-0012 | `source`/`medium`/`campaign` são texto livre normalizado (trim/lowercase); o catálogo de referência orienta relatórios e **não bloqueia** campanha nova — [integração §9](../../../../docs/tecnico/arquitetura/integracoes/integracao-ingestao-leads.md). |
| BR-0014 | Aviso de privacidade ausente/inválido (`privacyNoticeVersion`/`acknowledgedAt`) → 400 e nada é persistido; marketing é opt-in separado. |

## 4. Fluxo

```mermaid
flowchart LR
    A["Lead recebido"] --> B{"Campos obrigatórios?"}
    B -->|"não"| C["400"]
    B -->|"sim"| D{"Consentimento válido?"}
    D -->|"não"| C
    D -->|"sim"| E["Mapeia contato/interesse/organização"]
    E --> F["Normaliza source/medium/campaign"]
    F --> G["Persiste lead com origem"]
```

## 5. User stories desta feature

| ID | História | Critérios |
|---|---|---|
| [US-FEAT-0009.0003-0009](../user-stories/US-FEAT-0009.0003-0009-mapeamento-campos-origem.md) | Mapear campos e origem de aquisição | 3 AC |

## 6. Pendências resolvidas → hub

1. ✅ `PENDENCY-0013` — schema `1.0.0` e origem (texto livre + catálogo) aprovados → [hub](../../pendencias.md).

## 7. Critérios de aceite da feature (DoD)

- [ ] Lead chega com `source`/`medium`/`campaign` preenchidos e status correto.

## 8. Decisões pendentes deste documento

1. ✅ Valores canônicos de origem aprovados (2026-12-04) — [integração §9](../../../../docs/tecnico/arquitetura/integracoes/integracao-ingestao-leads.md).
