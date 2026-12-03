# ⚙️ TASK-0003 — Workflow CI (GitHub Actions)

| Campo | Valor |
|---|---|
| **Origem** | [ENABLER-0003 — CI](../enablers/ENABLER-0003-ci-github-actions.md) |
| **Projeto** | Sociera by FBSO · PRJ-CORP-2026-0000-CRM |
| **Sprint** | [Sprint 1](../../prj-produto/sprints/sprint-0001-fundacao-multi-tenancy.md) |
| **Dono** | Romeu Augusto |
| **Esforço** | 4h |
| **Depende de** | [TASK-0001](TASK-0001-estrutura-monorepo.md) |

## 1. Objetivo

Criar o workflow de CI no PR (build/testes backend + lint/typecheck/test frontend).

## 2. O que implementar/entregar

- `ci-sociera.yml` — **dispatcher, entrada única** do CI (`on: pull_request`, sem `paths:`): o job
  `changes` (`dorny/paths-filter`) detecta a stack alterada e chama o reusable correspondente; o job
  `gate` (`if: always()`) agrega e expõe **um único check required** chamado `ci-fbso` (nunca fica
  "skipped" — evita o gotcha de `paths:` + required checks no monorepo).
- `call-ci-frontend-sociera.yml` / `call-ci-backend-sociera.yml` — **reusáveis** (`on: workflow_call`)
  com o gate de cada stack (frontend: lint → typecheck → test · backend: build + test).
- `codeql-*-sociera.yml` · `build-native-sociera.yml` · `security-backend-sociera.yml` — **advisory**
  (SAST/build nativo/dependências), fora do gate de merge.
- Status check `ci-fbso` configurado para bloquear merge (PENDENCY-0008).

> *Desvio do "reusar via `uses:` da platform-standards" (self-contained com `-sociera`), registrado
> no [log da sprint §6](../../prj-produto/sprints/sprint-0001-fundacao-multi-tenancy.md).*

## 3. Critério de saída

- [ ] PR aberto dispara o `ci-sociera.yml`; código quebrado falha o check `ci-fbso`.

> ✅ **CI provado verde** (PR #1, merge `9ba5739`) e **gate repo-level ativo** no `develop`
> (branch protection com check `ci-fbso`, `strict`). Falta o **ruleset org-level** `develop`
> (PENDENCY-0008 — exige `admin:org` no token).
