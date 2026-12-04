# ✨ FEATURE-0003.0001 — Cadastro de Parties (PF/PJ)

| Campo | Valor |
|---|---|
| **Projeto** | Sociera by FBSO · PRJ-CORP-2026-0000-CRM |
| **Épico** | [EPIC-0003 — Cadastro de Parties](../epicos/EPIC-0003-cadastro-parties.md) |
| **B-REQ dona** | B-REQ-02 |
| **Prioridade** | Onda 1-Must (MVP) |
| **Requisitos** | B-REQ-02 |
| **Depende de** | FEATURE-0002.0004 (RLS/multi-tenant) |
| **Entra depois** | FEATURE-0003.0002 (busca) · FEATURE-0003.0003 (JSONB) |
| **User stories** | [US-0006](../user-stories/US-FEAT-0003.0001-0006-cadastro-parties.md) |
| **🔒 Travada por** | — (livre) |
| **Status** | 📝 Rascunho (2026-12-04) |

## 1. Objetivo de negócio

Cadastrar **pessoas físicas e organizações** em uma entidade única (`Party`), isolada por tenant,
para que o mesmo participante seja reutilizado em leads, clientes, fornecedores e demais papéis —
sem duplicação de cadastro (Party Model, [domain.md](../../../../docs/tecnico/domain.md)).

## 2. Escopo

### Entra
- Modelo `Party` (`INDIVIDUAL` / `ORGANIZATION`) no schema `parties`.
- CRUD (criar, consultar, listar e editar) com isolamento por tenant.
- Validação de identificador fiscal e unicidade **por tenant** (política a confirmar).
- RLS na tabela + grants automáticos do runtime (ADR-007).

### Fora (nesta feature)
- Busca e filtros avançados → FEATURE-0003.0002.
- Atributos customizados em JSONB → FEATURE-0003.0003.
- Papéis e relacionamentos → EPIC-0004.
- UI de cadastro → trilha de frontend (a criar).

## 3. Regras de negócio

| ID | Regra |
|---|---|
| BR-0002 | O tenant é sempre derivado do token autenticado — nunca de parâmetro do cliente. |
| BR-0004 | `tenant_id` nunca vem de parâmetro do cliente — sempre do contexto autenticado. |
| BR-0005 | Sem `app.current_tenant` definido, o banco nega acesso (fail-closed). |
| BR-0009 | `tax_id` é opcional, normalizado e **único por tenant entre registros ativos**; duplicidade → 409 `PARTY_TAX_ID_DUPLICATED` — [domain.md](../../../../docs/tecnico/domain.md). |

## 4. Fluxo

```mermaid
flowchart LR
    A["POST /api/parties"] --> B{"Dados válidos?"}
    B -->|"não"| C["400"]
    B -->|"sim"| D{"CPF/CNPJ já existe no tenant?"}
    D -->|"sim"| E["409"]
    D -->|"não"| F["Persiste Party no tenant"]
    F --> G["201 + id"]
```

## 5. User stories desta feature

| ID | História | Critérios |
|---|---|---|
| [US-FEAT-0003.0001-0006](../user-stories/US-FEAT-0003.0001-0006-cadastro-parties.md) | Cadastrar e consultar Parties (PF/PJ) | 3 AC |

## 6. Pendências resolvidas → hub

— (nenhuma pendência resolvida até o momento).

## 7. Critérios de aceite da feature (DoD)

- [ ] Party criada e consultada apenas no tenant do token (cross-tenant bloqueado).
- [ ] Identificador fiscal duplicado no mesmo tenant é rejeitado.
- [ ] CRUD coberto por teste de integração com RLS.

## 8. Decisões pendentes deste documento

1. ✅ Unicidade de identificadores fiscais por tenant aprovada (2026-12-04) — [domain.md](../../../../docs/tecnico/domain.md).
2. `[ ]` Campos mínimos obrigatórios por tipo (`INDIVIDUAL` × `ORGANIZATION`) — refinamento com PM/PO.
