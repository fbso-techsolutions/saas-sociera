# 🎯 Hub de Pendências — Sociera

> Questões que exigem **resposta/decisão** (dono + prazo) antes de avançar. Fonte única — itens de
> trabalho ficam no projeto ([PRD.md](PRD.md) · [rastreabilidade](prj-produto/rastreabilidade.md));
> decisão pendente fica aqui. Donos existem como papel no [equipe.md](equipe.md).

## Abertas

| ID | Pendência | Dono | Prazo | Status |
|---|---|---|---|---|
| PENDENCY-0003 | Kestra como componente de plataforma — exige ADR + blueprint na `platform-standards` antes de entrar no MVP | Arquiteto + Tech lead | — | ⬜ aberta |
| PENDENCY-0005 | Frontend mobile (React Native) — evolução; estrutura reservada em `frontend/mobile/` | PM/PO + Engenharia | — | ⬜ aberta |

## Respondidas

| ID | Pendência | Decisão | Data |
|---|---|---|---|
| — | CRM alvo | ✅ **Sociera** — CRM próprio (simples), novo produto (origem: PENDENCY-0018 do portal-fbso) | 2026-11-23 |
| — | ID do projeto | ✅ `PRJ-CORP-2026-0000-CRM` (área `CORP`) | 2026-11-26 |
| PENDENCY-0001 | Nome de marca | ✅ **Sociera** | 2026-11-26 |
| PENDENCY-0002 | Domínio próprio | ✅ **fbsosociera.com.br** | 2026-11-26 |
| PENDENCY-0004 | Mensageria dedicada | ✅ **Outbox + scheduler Quarkus + webhook HTTP** (sem broker no MVP); Kafka/RabbitMQ só se volume exigir — [ADR-004](../../docs/tecnico/arquitetura/adrs/adr-004-mensageria-outbox-scheduler.md) | 2026-11-26 |
| PENDENCY-0006 | Time/squad do CRM | ✅ **definido e alocado** — nomes + % em [equipe.md](equipe.md) | 2026-11-26 |
| PENDENCY-0007 | URL base + escopos do contrato de leads | ✅ **PRD/HML/DEV** (`api.{,hml.,dev.}fbsosociera.com.br`) + escopos `leads:read`/`leads:write` — [contrato](../../docs/tecnico/arquitetura/integracoes/contratos/openapi-ingestao-leads.yaml) | 2026-11-26 |
| PENDENCY-0008 | Rulesets de branch | ✅ **repo-level** (org-level bloqueado pelo plano **Free** — exige GitHub Team): `develop` branch protection clássica com check `ci-fbso` (strict) · `release/*` ruleset ativo (PR + no force-push) · `main` branch protection (1 approval + code owner review) | 2026-12-03 |
| PENDENCY-0009 | Token sem `sub`/`preferred_username` | ✅ **client scopes padrão restaurados** (`basic`/`profile`/`email`/`roles`/`web-origins`/`acr` + 24 mappers) no `realm-export.json` e atribuídos ao client `sociera-web`; token volta a emitir `sub`/`preferred_username`/`email`. `WhoAmIResource` → `jwt.getSubject()`. Obs.: `aud` segue ausente (audience resolve exige audience explícita — não crítico) | 2026-12-03 |
| PENDENCY-0010 | Papel de banco da aplicação (FEATURE-0002.0004 §8) | ✅ **`sociera_app`** (runtime, `NOSUPERUSER`/`NOBYPASSRLS`, sem DDL) + **`sociera_migrator`** (Flyway CLI, dono dos schemas/tabelas). Migração via **Flyway CLI em todos os ambientes**; `migrate-at-start=false` e `validate-at-start=true` no serviço — [ADR-007](../../docs/tecnico/arquitetura/adrs/adr-007-papeis-banco-migracao.md) · [TASK-0010](prj-tecnico/tasks/TASK-0010-migracao-flyway-papeis.md) | 2026-12-04 |
| PENDENCY-0011 | Matriz de papéis × recursos (RBAC) | ✅ **`tenant_admin` / `sales` / `viewer` + conta de serviço `svc-portal`** (`leads:write`). Permissões `party:read/write`, `lead:read/write`, `user:manage`, `role:read`; deny-by-default e claims-only — [matriz](../../docs/tecnico/seguranca/rbac-matriz.md) | 2026-12-04 |
| PENDENCY-0012 | Unicidade de identificador fiscal por tenant | ✅ **`tax_id` opcional, único por tenant entre ativos** — normalização (CPF dígitos; CNPJ maiúsculo alfanumérico) + validação de dígitos; índice parcial `(tenant_id, tax_id)` com `deleted_at IS NULL`; duplicidade → **409** `PARTY_TAX_ID_DUPLICATED`; exclusão lógica libera o documento — [domain.md](../../docs/tecnico/domain.md) | 2026-12-04 |
| PENDENCY-0013 | Schema/campos do lead + origem canônica | ✅ **Contrato `0.3.0` congelado como `1.0.0`** (`contact`/`interest`/`privacy` obrigatórios; `organization`/`message`/`acquisition` opcionais). Origem = **texto livre normalizado** (trim/lowercase) + catálogo de referência; LGPD: aviso reconhecido obrigatório, marketing opt-in separado — [contrato](../../docs/tecnico/arquitetura/integracoes/contratos/openapi-ingestao-leads.yaml) · [integração](../../docs/tecnico/arquitetura/integracoes/integracao-ingestao-leads.md) | 2026-12-04 |
| PENDENCY-0014 | Idempotência/dedup de leads | ✅ **`Idempotency-Key` obrigatória** (escopo por tenant, retenção **7 dias**): mesma chave+conteúdo → 200 replay; conteúdo divergente → 409 `IDEMPOTENCY_KEY_REUSED`; sem chave → 400. **Dedup por e-mail normalizado** no tenant → **201** com `status: ASSOCIATED` e `duplicate: true` (novo Lead ligado à Party existente; sem 409). Telefone não é chave — [integração §5/§6](../../docs/tecnico/arquitetura/integracoes/integracao-ingestao-leads.md) | 2026-12-04 |

> **Ritual:** atualizar a cada decisão; dono deve existir no [equipe.md](equipe.md).
