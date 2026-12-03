# 🔐 Secrets e Variables — Sociera

> Fonte única dos **secrets/variables** que o CI/CD da Sociera precisa. Criados no nível **org
> `fbso-techsolutions`** (`Org → Settings → Secrets and variables → Actions`) — herdados pelos repos;
> um secret de **repo** com o mesmo nome sobrescreve o da org (usar só em exceção).
> Padrão: [platform-standards/standards/engineering/github-org-settings.md](https://github.com/fbso-techsolutions/platform-standards/blob/main/standards/engineering/github-org-settings.md).

## 1. Secrets (org-level)

| Secret | Status | Propósito | Usado em |
|---|---|---|---|
| `NVD_API_KEY` | ✅ Criado · **em uso** | Chave da NVD (nvd.nist.gov) para o OWASP Dependency-Check | `.github/workflows/security-backend-sociera.yml` |
| `SONAR_TOKEN` | ✅ Criado · uso futuro | Token do SonarCloud (org `fbso-techsolutions`) — gate de qualidade (ADR-011, adiado) | `.github/workflows/call-ci-backend-sociera.yml` (rascunho) |
| `GH_PAT` | ✅ Criado · uso futuro | PAT de admin para o back-merge `main → develop` (o `GITHUB_TOKEN` não bypassa branch protection) | deploy (a criar) |

> `GITHUB_TOKEN` é **embutido** (não criar). Para push no GHCR, basta a permissão `packages: write`
> no job — sem secret novo (ou usar um PAT `write:packages`, que seria o próprio `GH_PAT`).

## 2. Variables (org-level)

| Variable | Status | Valor | Usado em |
|---|---|---|---|
| `DOCKER_REGISTRY` | ✅ Criado | `ghcr.io` *(confirmar valor configurado)* | deploy (a criar) — `build-native-sociera.yml` (rascunho) |
| `DOCKER_ORG` | ✅ Criado | `fbso-techsolutions` *(confirmar valor configurado)* | deploy (a criar) — `build-native-sociera.yml` (rascunho) |

> Valores fixos de CI (`java-version: '25'`, `ubuntu-24.04`, timeouts) seguem hardcoded no workflow
> — não precisam de variable.

## 3. Detalhes

### `NVD_API_KEY` — ✅ criado · em uso
- **Onde obter (referência):** https://nvd.nist.gov/developers/request-an-api-key (gratuito).
- **Sem a chave:** o `security-backend-sociera.yml` **pula o scan** (job sai verde, sem scan) — não bloqueia, mas não protege.
- **Escopo na org:** visível apenas para os repos Java (`saas-*`) via `--visibility selected`.

### `SONAR_TOKEN` — ✅ criado · uso futuro
- **Onde obter (referência):** SonarCloud → org `fbso-techsolutions` → *My Account → Security*.
- **Bloqueado por:** ADR-011 (começar com CodeQL; Sonar quando o time escalar).

### `GH_PAT` — ✅ criado · uso futuro
- **Onde obter (referência):** `GitHub → Settings → Developer settings → Personal access tokens` (classic, escopo `repo` + `workflow`).
- **Por quê:** o app `github-actions` não é aceito na bypass list da branch protection; só um PAT
  (respeitando `enforce_admins: false` na `develop`) faz o push do back-merge.
- **Fonte:** [github-repo-settings-branch-protection.md §6](https://github.com/fbso-techsolutions/platform-standards/blob/main/standards/engineering/github-repo-settings-branch-protection.md).

## 4. Rastreio

- Workflows: [`.github/workflows/`](../../../.github/workflows)
- Padrão da org: [github-org-settings.md](https://github.com/fbso-techsolutions/platform-standards/blob/main/standards/engineering/github-org-settings.md)
