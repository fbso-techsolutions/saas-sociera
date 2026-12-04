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

- [x] PR aberto dispara o `ci-sociera.yml`; código quebrado falha o check `ci-fbso`.

> ✅ **CI provado verde** (PR #1, merge `9ba5739`) e **gate repo-level ativo** no `develop`
> (branch protection com check `ci-fbso`, `strict`). Falta o **ruleset org-level** `develop`
> (PENDENCY-0008 — exige `admin:org` no token).

## 4. Execução (log)

| Data | Ação/Comando | Resultado esperado | Resultado obtido |
|---|---|---|---|
| 2026-12-01 | `.github/workflows/` — CI frontend/backend + SAST CodeQL + build nativo + security dependency-check | build/test + lint/typecheck/test no PR | ✅ pipelines criados (status check/branch protection → PENDENCY-0008) |
| 2026-12-03 | Refatoração para **dispatcher** `ci-sociera.yml` (`changes`/`gate`) + reusáveis `call-ci-frontend-sociera.yml` / `call-ci-backend-sociera.yml`; demais workflows renomeados `*-sociera` | check required único `ci-fbso` (evita skipped em `paths:`) | ✅ PR #1 verde · gate repo-level `develop` ativo (`ci-fbso`, strict) |
| 2026-12-03 | Mandrel `version: 'mandrel-25.0.4.1-Final'` + `java-version: '25'`; smoke test `App.test.tsx` | CI verde no PR | ✅ merge `9ba5739` |
| 2026-12-03 | CodeQL backend: JDK 25 antes do `init`; PENDENCY-0008 fechada (repo-level: `develop` BP + `release/*` ruleset + `main` BP) | CodeQL verde · gates ativos | ✅ PR #2 · org-level bloqueado pelo plano Free → decisão repo-level |
| 2026-12-03 | infra → `call-ci-infra-sociera.yml` (workflow_call) + smoke test funcional (jq · compose config · up --wait · OIDC do realm · teardown) + `.env.example` | smoke test verde | ✅ PR #3 · infra evolui independente |

**Decisões/desvios:** CI **self-contained** com sufixo `-sociera` (em vez de `uses:` direto da `platform-standards`), registrado no [log da sprint §6](../../prj-produto/sprints/sprint-0001-fundacao-multi-tenancy.md). Check required padronizado `ci-fbso`; rulesets org-level bloqueados pelo plano Free (ver PENDENCY-0008).

## 5. Runbook

### 5.1 Validar (CI no PR)

```bash
# na raiz do repositório, com um PR aberto para develop
gh pr checks <PR>            # deve mostrar o check "ci-fbso" (e os jobs de stack)
gh run list --workflow=ci-sociera.yml --limit 5
```

### 5.2 Reexecutar um run que falhou

```bash
gh run rerun <RUN_ID> --failed
# ou: Actions → ci-sociera → Re-run failed jobs
```

> ⚠️ O GitHub só dispara workflows presentes na **branch base** (`develop`); alterações no CI só
> valem para PRs abertos depois do merge do workflow.
