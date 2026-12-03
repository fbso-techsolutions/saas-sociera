# 🎯 Hub de Pendências — Sociera

> Questões que exigem **resposta/decisão** (dono + prazo) antes de avançar. Fonte única — itens de
> trabalho ficam no projeto ([PRD.md](PRD.md) · [rastreabilidade](prj-produto/rastreabilidade.md));
> decisão pendente fica aqui. Donos existem como papel no [equipe.md](equipe.md).

## Abertas

| ID | Pendência | Dono | Prazo | Status |
|---|---|---|---|---|
| PENDENCY-0003 | Kestra como componente de plataforma — exige ADR + blueprint na `platform-standards` antes de entrar no MVP | Arquiteto + Tech lead | — | ⬜ aberta |
| PENDENCY-0005 | Frontend mobile (React Native) — evolução; estrutura reservada em `frontend/mobile/` | PM/PO + Engenharia | — | ⬜ aberta |
| PENDENCY-0009 | Token OIDC sem claims padrão (`sub`, `preferred_username`, `aud`). **Causa:** realm `sociera` importado sem os client scopes padrão (`basic`→`sub` via `oidc-sub-mapper`; `profile`→`preferred_username`). **Passos:** (1) restaurar scopes `basic`/`profile`/`email`/`roles`/`web-origins`/`acr` + mappers no `realm-export.json` · (2) marcar `defaultDefaultClientScopes` · (3) re-importar (`down -v && up -d`) · (4) verificar `sub`/`preferred_username`/`aud` no token · (5) `WhoAmIResource` → `jwt.getSubject()`. **Impacto:** identificação de usuário (multi-tenancy TASK-0007/0008) | Arquiteto + Tech lead | — | ⬜ aberta |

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

> **Ritual:** atualizar a cada decisão; dono deve existir no [equipe.md](equipe.md).
