# ✨ FEATURE-0002.0003 — RBAC (papéis e permissões)

| Campo | Valor |
|---|---|
| **Projeto** | Sociera by FBSO · PRJ-CORP-2026-0000-CRM |
| **Épico** | [EPIC-0002 — Identidade e Multi-tenancy](../epicos/EPIC-0002-identidade-multi-tenancy.md) |
| **B-REQ dona** | B-REQ-01 |
| **Prioridade** | Onda 2-Should (MVP completo) |
| **Requisitos** | B-REQ-01 |
| **Depende de** | FEATURE-0002.0001 (auth OIDC) |
| **Entra depois** | — |
| **User stories** | [US-0005 — RBAC por recurso/ação](../user-stories/US-FEAT-0002.0003-0005-rbac-recursos.md) |
| **🔒 Travada por** | — (livre) |
| **Status** | 📝 Rascunho — Sprint 2 (2026-12-04) |

## 1. Objetivo de negócio

Controlar o que cada usuário pode ver/fazer dentro do tenant (papéis e permissões), sem expor
dados de outros contextos.

## 2. Escopo

### Entra
- Papéis e permissões (RBAC) mapeados ao Keycloak.
- Autorização por recurso/ação.

### Fora (nesta feature)
- Administração self-service de tenant → Fase 4.

## 3. Regras de negócio

| ID | Regra |
|---|---|
| BR-0001 | Toda rota de API exige token OIDC válido, exceto healthcheck. |
| BR-0002 | O tenant é sempre derivado do token autenticado — nunca de parâmetro do cliente. |
| BR-0006 | Autorização é deny-by-default: recurso/ação sem permissão declarada é bloqueado. |
| BR-0007 | Papéis e permissões vêm exclusivamente das claims do token; valores forjados no corpo/header são ignorados. |
| BR-0008 | A matriz papéis × recursos é a fonte única da autorização — [matriz RBAC](../../../../docs/tecnico/seguranca/rbac-matriz.md). |

## 4. Fluxo

```mermaid
flowchart LR
    A["Requisição com token"] --> B{"Token OIDC válido?"}
    B -->|"não"| C["401"]
    B -->|"sim"| D["Extrai papéis/permissões do token"]
    D --> E{"Permissão para o recurso/ação?"}
    E -->|"não"| F["403 (nada persistido)"]
    E -->|"sim"| G["Executa a ação"]
```

## 5. User stories desta feature

| ID | História | Critérios |
|---|---|---|
| [US-FEAT-0002.0003-0005](../user-stories/US-FEAT-0002.0003-0005-rbac-recursos.md) | Aplicar RBAC por recurso/ação | 3 AC |

## 6. Pendências resolvidas → hub

— (nenhuma pendência resolvida até o momento).

## 7. Critérios de aceite da feature (DoD)

- [ ] Usuário sem permissão é bloqueado (403) na ação protegida.

## 8. Decisões pendentes deste documento

1. ✅ Matriz de papéis × recursos aprovada (2026-12-04) — [matriz RBAC](../../../../docs/tecnico/seguranca/rbac-matriz.md).
