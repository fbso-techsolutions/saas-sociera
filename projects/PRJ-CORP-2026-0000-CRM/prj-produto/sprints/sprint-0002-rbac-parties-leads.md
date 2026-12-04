# 🗓️ Sprint 2 — RBAC, Parties e Leads · (período a confirmar)

> **Status:** `📝 Rascunho (2026-12-04)` · **Sprint Goal:** "Habilitar autorização por papéis (RBAC), o cadastro de Parties (PF/PJ) e a ingestão de leads do portal sobre a base multi-tenant da Sprint 1." · **Board:** [board-sprint-0002.md](board-sprint-0002.md) · **Verdade única do corte:** este documento

| Campo | Valor |
|---|---|
| **Empresa / Marca** | Sociera by FBSO |
| **Projeto** | Sociera by FBSO · PRJ-CORP-2026-0000-CRM |
| **Sprint** | Sprint 2 — RBAC, Parties e Leads |
| **Período** | — (a confirmar; sugestão **04/01–15/01/2027**, após o recesso de fim de ano) |
| **Sprint Goal** | RBAC + cadastro de Parties + ingestão de leads sobre a base multi-tenant |
| **Foco** | primeira camada de negócio (Party) + integração portal → CRM |
| **Capacidade** | ver §3 |
| **Escopo** | ver §2 — 4 stories comprometidas + 1 stretch |
| **Documentos-âncora** | [backlog](../../../../docs/produto/backlog/BACKLOG-LIST.md) · [board](board-sprint-0002.md) · [DoR](checklist-dor-sprint-0002.md) |
| **Dono do documento** | Tech lead (Romeu Augusto) + PM/PO (Marcela Bianco) |

## 1. Sprint Goal

### 1.1 Objetivo

Sobre a fundação multi-tenant da Sprint 1, entregar a **autorização por papéis**, o **cadastro de
Parties** e a **ingestão de leads do portal** — destravando o primeiro fluxo de negócio ponta a
ponta e a Release 2 do `portal-fbso`.

### 1.2 Valor de negócio

Sem RBAC e cadastro de Parties, o CRM não opera com segurança nem representa o relacionamento.
Sem a ingestão de leads, o portal continua sem destino para as manifestações de interesse. Esta
sprint transforma a base técnica em **operação comercial real** (dogfooding da FBSO Tech Services).

### 1.3 Resultados esperados

- [ ] Usuário sem permissão recebe 403 nas ações protegidas (RBAC efetivo).
- [ ] Party (PF/PJ) criada e consultada apenas no tenant do token.
- [ ] Contrato de ingestão de leads publicado em **1.0.0**.
- [ ] Lead do portal persistido com idempotência e evento `lead.created` na Outbox.
- [ ] (Stretch) origem de aquisição (`source`/`medium`/`campaign`) persistida.

## 2. Escopo da Sprint (o corte)

### 2.1 Itens comprometidos

| Item | SP/JS | Tipo | Tasks | Depende de | 🔒 Travada por |
|---|---|---|---|---|---|
| [US-FEAT-0002.0003-0005 — RBAC por recurso/ação](../user-stories/US-FEAT-0002.0003-0005-rbac-recursos.md) | 5 | 💬 Story | [TASK-0011](../../prj-tecnico/tasks/TASK-0011-rbac-keycloak.md) · [TASK-0012](../../prj-tecnico/tasks/TASK-0012-rbac-autorizacao.md) | US-0002 ✅ | — (livre) |
| [US-FEAT-0003.0001-0006 — Cadastro de Parties](../user-stories/US-FEAT-0003.0001-0006-cadastro-parties.md) | 8 | 💬 Story | [TASK-0013](../../prj-tecnico/tasks/TASK-0013-parties-modelo-rls.md) · [TASK-0014](../../prj-tecnico/tasks/TASK-0014-parties-crud.md) | US-0004 ✅ · US-0005 | — (livre) |
| [US-FEAT-0009.0001-0007 — Contrato de ingestão](../user-stories/US-FEAT-0009.0001-0007-contrato-ingestao-leads.md) | 3 | 💬 Story | [TASK-0015](../../prj-tecnico/tasks/TASK-0015-contrato-ingestao-leads.md) | US-0002 ✅ | — (livre) |
| [US-FEAT-0009.0002-0008 — Endpoint de ingestão](../user-stories/US-FEAT-0009.0002-0008-endpoint-ingestao-lead.md) | 8 | 💬 Story | [TASK-0016](../../prj-tecnico/tasks/TASK-0016-leads-modelo-dedup.md) · [TASK-0017](../../prj-tecnico/tasks/TASK-0017-leads-endpoint-idempotencia.md) | US-0006 · US-0007 | — (livre) |
| **Total comprometido** | **24 SP** | | | | |
| [US-FEAT-0009.0003-0009 — Mapeamento de origem](../user-stories/US-FEAT-0009.0003-0009-mapeamento-campos-origem.md) | 3 | 💬 Story (stretch) | [TASK-0018](../../prj-tecnico/tasks/TASK-0018-leads-mapeamento-origem.md) | US-0008 | — (livre) |

### 2.2 Itens não incluídos

- **UI (React)** de RBAC, Parties e Leads: trilha de frontend separada (stories a criar) — o corte desta sprint é API/backend.
- `FEATURE-0003.0002` (busca/filtros) e `FEATURE-0003.0003` (JSONB): dependem de 0003.0001 — Sprint 3+.
- `EPIC-0004` (papéis/relacionamentos), `EPIC-0005` (pipeline), `EPIC-0006` (deals), `EPIC-0007` (atividades): Sprint 3+.
- `FEATURE-0008.0001` (audit log): depende da política LGPD — Sprint 3+.
- `FEATURE-0012.0001` (Outbox): Fase 2 (a base já existe).

### 2.3 Premissas e restrições

**Premissas:** Sprint 1 concluída (OIDC, tenant, RLS, papéis/migração) · contrato de leads em
**proposta 0.3.0** · Keycloak/Postgres via Docker. **Restrições:** sem deploy nesta sprint ·
período de fim de ano pode reduzir a capacidade · frontend fora do corte.

## 3. Capacidade e estimativas

### 3.1 Capacidade da equipe

| Papel / Pessoa | Disponibilidade bruta (sprint) | Observação |
|---|---|---|
| Dev backend (Thiago Daniel) | 80 h | caminho crítico |
| Dev frontend (Felipe Luiz) | 80 h | **sem stories no corte** — apoio em testes/setup ou antecipar UI |
| Infra (Lourival Louro) | 20 h | 25% |
| QA (Patricia Varra) | 20 h | 25% (isolamento/ingestão) |
| Tech Lead (Romeu Augusto) | 80 h | RBAC + revisão |
| PM/PO (Marcela Bianco) | 80 h | decisões de schema/RBAC |

### 3.2 Alocação por tipo (capacity allocation — guia §4.1)

| Fatia | % | Volume |
|---|---|---|
| Valor de negócio (stories) | ~85% | 24 SP (+3 stretch) |
| Enablers / infraestrutura | ~10% | suporte a Keycloak/ambiente |
| Débito técnico + bugs | ~5% | — |

## 4. Riscos, dependências e travas

### 4.1 Riscos

| ID | Risco | Impacto | Probabilidade | Mitigação | Responsável |
|---|---|---|---|---|---|
| RISK-0002 | Decisões de produto (RBAC/fiscal/lead) atrasam e a sprint não fecha o DoR | Alto | Média | decisões fechadas em 2026-12-04 (PENDENCY-0011…0014); validar PO antes do Planning | PM/PO + Tech Lead |
| RISK-0003 | Schema do lead divergente do formulário do portal | Alto | Média | revisão conjunta do contrato (TASK-0015) | Thiago + Marcela |
| RISK-0004 | Recesso de fim de ano reduz a capacidade | Médio | Alta | confirmar período e cortar o stretch se necessário | Tech Lead |
| RISK-0005 | Frontend fora do corte gera features sem UI | Médio | Alta | criar stories de UI e priorizar na Sprint 3 | PM/PO |

### 4.2 Dependências e bloqueios

- ✅ **PENDENCY-0011** — matriz RBAC papéis × recursos aprovada — [matriz](../../../../docs/tecnico/seguranca/rbac-matriz.md).
- ✅ **PENDENCY-0012** — unicidade de identificadores fiscais por tenant aprovada — [domain.md](../../../../docs/tecnico/domain.md).
- ✅ **PENDENCY-0013** — schema do lead `1.0.0` + origem (texto livre + catálogo) aprovados — [contrato](../../../../docs/tecnico/arquitetura/integracoes/contratos/openapi-ingestao-leads.yaml).
- ✅ **PENDENCY-0014** — idempotência (retenção 7 dias) e dedup por e-mail (`ASSOCIATED`, sem 409) aprovadas — [integração §5/§6](../../../../docs/tecnico/arquitetura/integracoes/integracao-ingestao-leads.md).
- Nenhum bloqueio externo; registrar `BLOCKER-{NNNN}` no [hub](../../pendencias.md) se surgir.

## 5. Critérios de sucesso e DoD

### 5.1 Critérios de sucesso da sprint

- [ ] 4 stories comprometidas com DoD fechado (RBAC + Parties + contrato + endpoint).
- [ ] Teste de isolamento cross-tenant verde em Parties e Leads.
- [ ] Contrato 1.0.0 aprovado pelo portal.
- [ ] (Stretch) mapeamento de origem entregue se a capacidade permitir.

### 5.2 Definition of Done (DoD)

**Referência:** [DoD do projeto](../../../../docs/tecnico/dod.md) — padrão compartilhado (código, testes, review, CI verde, evidência, multi-tenant).

## 6. Execução (log)

> 📓 **Diário de execução** — registra o **como** (comandos, decisões, desvios) de cada tarefa.
> O **status** continua no [board](board-sprint-0002.md); aqui fica a **trilha de auditoria**.
> Regra: **toda tarefa executada ganha uma linha aqui**, no mesmo passo.

| Data | Item | O que foi feito (comandos/ações) | Decisões/desvios |
|---|---|---|---|
| 2026-12-04 | **PENDENCY-0011 — Matriz RBAC** | Criado `docs/tecnico/seguranca/rbac-matriz.md` (fonte única); propagado para `pendencias.md` (→ Respondidas), `PRD.md` §10, FEATURE-0002.0003, US-0005, TASK-0011, EPIC-0002, sprint §4.2/§10, board e checklist | **Decisão (opção 1):** 3 papéis humanos — `tenant_admin`, `sales`, `viewer` — + conta de serviço `svc-portal` (client credentials, escopo `leads:write`). Permissões `party:read/write`, `lead:read/write`, `user:manage` (`tenant_admin`), `role:read` (`tenant_admin`). Regras: formato `recurso:ação`; papéis/permissões só do token (client roles Keycloak); deny-by-default; `svc-portal` só `leads:write`. Fonte: [matriz RBAC](../../../../docs/tecnico/seguranca/rbac-matriz.md) |
| 2026-12-04 | **PENDENCY-0012 — Unicidade fiscal** | Propagado para `pendencias.md`, `PRD.md` §10, `domain.md` §3, FEATURE-0003.0001 (`BR-0009`), US-0006, EPIC-0003, TASK-0013, TASK-0014, sprint, board e checklist | **Decisão:** `tax_id` **opcional**; quando informado, **único por tenant entre registros ativos**. Normalização: CPF só dígitos (11); CNPJ maiúsculo alfanumérico + 2 dígitos verificadores. Índice único parcial `(tenant_id, tax_id)` com `tax_id IS NOT NULL AND deleted_at IS NULL`. Duplicidade → **409** `PARTY_TAX_ID_DUPLICATED`. Exclusão lógica libera o documento (histórico preservado). Escopo por tenant (sem vazamento entre clientes). Fonte: [domain.md](../../../../docs/tecnico/domain.md) |
| 2026-12-04 | **PENDENCY-0013 — Schema do lead + origem** | Contrato `0.3.0-proposta` → **`1.0.0`** no `openapi-ingestao-leads.yaml`; doc de integração (§5/§8/§9) atualizado; propagado para `pendencias.md`, `PRD.md` §10, FEATURE-0009.0001/0003, US-0007/US-0009, TASK-0015, TASK-0018, EPIC-0009, sprint, board e checklist | **Decisão:** adotar o schema `0.3.0` como `1.0.0` sem cortes — `contact`/`interest`/`privacy` obrigatórios; `organization`/`message`/`acquisition` opcionais. Origem (`source`/`medium`/`campaign`) = **texto livre normalizado** (trim/lowercase, máx. 200) + catálogo de referência (§9) que **não bloqueia** campanha nova. LGPD: `privacyNoticeVersion` + `acknowledgedAt` obrigatórios; marketing é opt-in separado. Fonte: [contrato](../../../../docs/tecnico/arquitetura/integracoes/contratos/openapi-ingestao-leads.yaml) · [integração §9](../../../../docs/tecnico/arquitetura/integracoes/integracao-ingestao-leads.md) |
| 2026-12-04 | **PENDENCY-0014 — Idempotência/dedup** | Contrato (201/409) e doc de integração (§5/§6) atualizados; propagado para `pendencias.md`, `PRD.md` §10, FEATURE-0009.0002 (`BR-0015`/`BR-0016`/`BR-0017`), US-0008 (Gherkin), TASK-0016, TASK-0017, EPIC-0009, sprint, board e checklist | **Decisão:** `Idempotency-Key` **obrigatória** (escopo por tenant, retenção **7 dias** + job de limpeza). Mesma chave+conteúdo → **200** replay (`Idempotency-Replayed`); conteúdo divergente → **409** `IDEMPOTENCY_KEY_REUSED`; sem chave → **400**. **Dedup por e-mail normalizado** (trim/lowercase) no tenant → **201** `status: ASSOCIATED` / `duplicate: true` (novo Lead ligado à Party existente; **sem 409**). Telefone não é chave no MVP; criação serializada por advisory lock. **Desvio:** resolvida contradição do 409 `DUPLICATED` (TASK-0017 × contrato) a favor do contrato. Fonte: [integração §5/§6](../../../../docs/tecnico/arquitetura/integracoes/integracao-ingestao-leads.md) |

## 10. Decisões pendentes deste documento

1. `[ ]` **Período da sprint** — confirmar 04/01–15/01/2027 (recesso de fim de ano) — PM/PO + Tech Lead.
2. ✅ **Matriz RBAC** — aprovada em 2026-12-04 — [matriz](../../../../docs/tecnico/seguranca/rbac-matriz.md).
3. ✅ **Unicidade fiscal por tenant** — aprovada em 2026-12-04 — [domain.md](../../../../docs/tecnico/domain.md).
4. ✅ **Schema/campos do lead + origem** — aprovados em 2026-12-04 — [contrato](../../../../docs/tecnico/arquitetura/integracoes/contratos/openapi-ingestao-leads.yaml).
5. ✅ **Idempotência/dedup do lead** — aprovadas em 2026-12-04 — [integração §5/§6](../../../../docs/tecnico/arquitetura/integracoes/integracao-ingestao-leads.md).
