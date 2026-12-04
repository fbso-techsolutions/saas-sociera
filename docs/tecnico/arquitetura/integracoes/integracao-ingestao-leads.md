# 🔌 Integração — Ingestão de Leads (portal → Sociera)

| Campo | Valor |
|---|---|
| **Responde** | FEATURE-0009.0001 (contrato de solução) — [card](../../../../projects/PRJ-CORP-2026-0000-CRM/prj-produto/features/FEATURE-0009.0001-contrato-solucao-lead.md) |
| **Requisitos** | B-REQ-06 (receber leads do portal automaticamente) |
| **Decisão** | [ADR-001 (estratégia de integrações)](https://github.com/fbso-techsolutions/platform-standards/blob/main/governance/adrs/adr-001-estrategia-integracoes.md) — contrato de solução (OpenAPI + SDK + webhook) · [ADR-004 (ACL + Outbox)](https://github.com/fbso-techsolutions/platform-standards/blob/main/standards/architecture/guardrail-eventos-outbox.md) |
| **Contrato** | [openapi-ingestao-leads.yaml](contratos/openapi-ingestao-leads.yaml) |
| **Dono** | Eng (Thiago Daniel) + PM/PO (Marcela Bianco) |
| **Consumido por** | [portal-fbso FEATURE-0006.0003](https://github.com/fbso-techsolutions/portal-fbso) (envio de leads) |
| **Status** | ✅ **APROVADO (1.0.0)** — schema congelado (PENDENCY-0013); URL base/escopos definidos (PENDENCY-0007) |

## 1. Objetivo e escopo (CRUD — domínio de Leads)

- **Ingestão (`POST /v1/leads`):** o portal envia um lead e o Sociera o persiste como Party
  (role `LEAD`) com origem de aquisição e evidência de privacidade (LGPD). Idempotente via
  `Idempotency-Key`.
- **Consulta (`GET /v1/leads` e `/v1/leads/{leadId}`):** listagem e detalhe para o CRM interno.

## 2. Visão da integração

```mermaid
flowchart LR
    subgraph PORTAL["portal-fbso (consumidor)"]
        FORM["Formulário\n(contato/interesse/consultoria)"]
        W["Worker/API\n(FEATURE-0006.0002)"]
    end
    subgraph SOCIERA["Sociera (monólito modular)"]
        API["POST /v1/leads"]
        PORT["LeadIngestionPort\n(porta)"]
        AD["LeadIngestionAdapter\n(ACL — ADR-004)"]
        OUT["Outbox"]
    end
    FORM --> W -->|"envia lead + Idempotency-Key"| API
    API --> PORT --> AD --> OUT
    AD -->|"persiste Party (role LEAD)"| OUT
```

## 3. Componentes (ACL)

```mermaid
classDiagram
    class LeadIngestionPort {
        <<interface>>
        +ingest(tenantId, LeadCreate, idempotencyKey) LeadCreated
    }
    class LeadIngestionAdapter {
        +ingest(tenantId, LeadCreate, idempotencyKey) LeadCreated
    }
    class LeadMapper {
        +toParty(dto) Party
    }
    class LeadDeduplicator {
        +findByKey(key) Lead?
        +findByEmail(tenantId, email) Lead?
    }
    class OutboxPublisher

    LeadIngestionPort <|.. LeadIngestionAdapter
    LeadIngestionAdapter --> LeadMapper
    LeadIngestionAdapter --> LeadDeduplicator
    LeadIngestionAdapter --> OutboxPublisher
```

## 4. Fluxo — ingestão de lead

```mermaid
sequenceDiagram
    participant P as portal-fbso
    participant API as POST /v1/leads
    participant AD as LeadIngestionAdapter
    participant OUT as Outbox
    P->>API: POST /v1/leads + Idempotency-Key
    API->>AD: ingest(tenantId, dto, key)
    AD->>AD: dedup por key/email
    alt novo lead
        AD->>OUT: persiste Party(LEAD) + evento lead.created
        OUT-->>P: 201 {id, status:NEW}
    else e-mail já existente
        AD->>OUT: cria Lead ligado à Party existente + evento lead.created
        OUT-->>P: 201 {id, status:ASSOCIATED, duplicate:true}
    end
```

## 5. Contrato

- **`POST /v1/leads`** (`ingestLead`) — corpo `LeadIngestionRequest` (`contact` + `interest` +
  `privacy` obrigatórios; `organization`/`message`/`acquisition` opcionais) + header
  `Idempotency-Key` (obrigatório) e `X-Correlation-ID` (opcional).
- **`GET /v1/leads`** (`listLeads`) — listagem com filtros (`status`/`category`/`email`) e paginação.
- **`GET /v1/leads/{leadId}`** (`getLead`) — detalhe.
- **Idempotência (distinta da dedup):** mesma chave + mesmo conteúdo → **200** (replay, header
  `Idempotency-Replayed`) · mesma chave + conteúdo diferente → **409** `IDEMPOTENCY_KEY_REUSED` ·
  primeira vez → **201** · sem chave → **400** `IDEMPOTENCY_KEY_REQUIRED`. Chave com escopo por
  tenant e retenção de **7 dias**.
- **Dedup:** e-mail normalizado (trim/lowercase) por tenant → cria um **novo Lead** ligado à Party
  existente, **201** com `status: ASSOCIATED` e `duplicate: true` (sem 409). Telefone normalizado
  E.164 (não é chave isolada).
- **Multi-tenancy:** `tenant_id` das **claims do token JWT** (Keycloak) — nunca de header/parâmetro.
- **Schema 1.0.0 (PENDENCY-0013):** `contact`/`interest`/`privacy` obrigatórios;
  `organization`/`message`/`acquisition` opcionais. `contact` é sempre pessoa (`INDIVIDUAL`);
  `organization` representa a empresa (`ORGANIZATION`).
- **Origem:** `source`/`medium`/`campaign` são **texto livre normalizado** (trim + lowercase, máx.
  200). O catálogo de referência (§9) orienta relatórios, mas **não bloqueia** campanha nova.
- **LGPD:** `privacy.privacyNoticeVersion` + `privacy.acknowledgedAt` obrigatórios;
  `privacy.marketing.accepted` é opt-in **separado** (default `false`) e **não** bloqueia a ingestão.
- **Erros:** RFC 9457 (`application/problem+json`).
- **Evento de saída:** `lead.created` (versionado).

## 6. Resiliência e erros

| Situação | Resposta |
|---|---|
| Reenvio com mesma `Idempotency-Key` (retry) | **200** com o lead original (não duplica) |
| Mesma chave + conteúdo diferente | **409** `IDEMPOTENCY_KEY_REUSED` |
| Sem `Idempotency-Key` | **400** `IDEMPOTENCY_KEY_REQUIRED` |
| Nova chave + e-mail já existente no tenant | **201** `duplicate: true` / `ASSOCIATED` (novo Lead ligado à Party) |
| Consentimento `false`/sem evidência (version/timestamp) | 400 (LGPD) |
| Sociera indisponível | portal registra pendência + retry |
| Falha no processamento | Outbox reentrega (at-least-once, consumidor idempotente) |

**Dedup:** chave primária = `email` normalizado por tenant; telefone normalizado em E.164 (não é
chave de dedup isolada no MVP — evita falso-positivo de leads que compartilham número). A criação da
Party é serializada por advisory lock transacional para evitar corrida entre submissões simultâneas.

## 7. Pendências de fechamento

1. ✅ **Modelagem (P3–P6)** — catálogo unificado `offerings` (SaaS + consultoria) · `contact`
   sempre pessoa (INDIVIDUAL) + `organization` = empresa B2B · `category` só macro
   (`SAAS`/`CONSULTING`/`PARTNERSHIP`/`OTHER`) · `status` = `NEW`/`ASSOCIATED`.
2. ✅ **Escopo (P7)** — API CRUD: `POST` (ingestão) + `GET` (listar/detalhar).
3. ✅ **Segurança (P1)** — `oauth2` com `clientCredentials` (escopo `leads:write`) + `authorizationCode` (escopo `leads:read`).
4. ✅ **URL base + escopos definitivos** — PRD/HML/DEV definidos + escopos `leads:read`/`leads:write` — [PENDENCY-0007](../../../../projects/PRJ-CORP-2026-0000-CRM/pendencias.md).
5. ✅ **Schema do lead** — contrato `0.3.0` congelado como **1.0.0** (PENDENCY-0013).
6. ✅ **Origem de aquisição** — texto livre normalizado + catálogo de referência (§9); sem enum fechado (PENDENCY-0013).
7. ✅ **Idempotência/dedup** — chave obrigatória (retenção 7 dias); dedup por e-mail → novo Lead `ASSOCIATED` (201), sem 409 (PENDENCY-0014).

## 9. Catálogo de referência de origem

> **Não é validação.** A ingestão aceita qualquer valor (texto livre normalizado). O catálogo existe
> para padronizar relatórios e dashboards; valores fora da lista continuam válidos e são agrupados
> como "outros" na análise.

| `source` (referência) | Uso típico |
|---|---|
| `google` | Busca/pago no Google |
| `linkedin` | LinkedIn orgânico ou pago |
| `direct` | Acesso direto / sem referrer |
| `indicacao` | Indicação de cliente/parceiro |
| `evento` | Evento, feira ou webinário |
| `email` | Campanha de e-mail |
| `outro` | Demais origens |

`medium` segue a convenção UTM (`cpc`, `organic`, `social`, `email`, `referral`, `event`, …) e
`campaign` é o nome livre da campanha.

## 8. Rastreabilidade

| Elemento | ADR/Regra | Onde vive |
|---|---|---|
| `LeadIngestionPort` (ACL) | ADR-001 · ADR-004 | §3 |
| Idempotência (`Idempotency-Key` + dedup) | ADR-004 (Outbox/idempotência) · PENDENCY-0014 | §5, §6 |
| Dedup por e-mail → `ASSOCIATED` | PENDENCY-0014 | §5, §6 |
| Evento `lead.created` (versionado) | guardrail-eventos-outbox | §5 |
| Consentimento LGPD obrigatório | PENDENCY-0019 (portal) | §5 (campo `consent`) |
