#!/usr/bin/env bash
# merge-sync.sh — merge com bypass de regras + delete da branch + sync local.
#
# Uso:
#   ./merge-sync.sh <numero-do-pr|url|branch> [branch-base]
#   ./merge-sync.sh 38               # PR #38, base develop
#   ./merge-sync.sh feat/x develop   # por nome de branch
#
# Equivale, em um comando, a: UI (bypass + merge + delete branch) + sync local.
set -euo pipefail

REPO_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$REPO_DIR"

# ── 1. Argumentos ────────────────────────────────────────────────────────────
PR_REF="${1:-}"
BASE_BRANCH="${2:-develop}"

if [ -z "$PR_REF" ]; then
  echo "❌ Informe o PR (número, URL ou branch) a mergear."
  echo "Uso: ./merge-sync.sh <numero-do-pr|url|branch> [branch-base]"
  exit 1
fi

# ── 2. Repo correto ──────────────────────────────────────────────────────────
if ! git rev-parse --is-inside-work-tree >/dev/null 2>&1; then
  echo "❌ Execute dentro do repositório."
  exit 1
fi
REMOTE_URL="$(git config --get remote.origin.url || true)"
if [[ "$REMOTE_URL" != *"saas-sociera"* ]]; then
  echo "❌ Repositório inesperado: ${REMOTE_URL:-<sem remote>}"
  echo "   Este script é para o repo 'saas-sociera'."
  exit 1
fi

# ── 3. Working tree limpo ────────────────────────────────────────────────────
if ! git diff --quiet || ! git diff --cached --quiet; then
  echo "⚠️  Working tree com mudanças não commitadas. Commit/stash antes."
  exit 1
fi

CURRENT_BRANCH="$(git branch --show-current)"
# Branch do PR sendo mergeado (para limpeza residual correta — não confundir com a branch atual).
PR_BRANCH="$(gh pr view "$PR_REF" --json headRefName -q .headRefName 2>/dev/null || true)"

# ── 4. Preview + merge com bypass ────────────────────────────────────────────
echo "ℹ️  PR: $PR_REF (branch: ${PR_BRANCH:-?}) · base: $BASE_BRANCH · branch atual: $CURRENT_BRANCH"
echo "🚀 gh pr merge (bypass rules) + delete branch..."
gh pr merge "$PR_REF" --merge --admin --delete-branch

# ── 5. Sincroniza local ──────────────────────────────────────────────────────
echo "🔄 checkout $BASE_BRANCH + pull --ff-only + prune..."
git checkout "$BASE_BRANCH"
git pull --ff-only origin "$BASE_BRANCH"
git fetch --prune

# ── 6. Remove branch local residual do PR (gh não apaga branch checkeada) ─────
if [ -n "$PR_BRANCH" ] && [ "$PR_BRANCH" != "$BASE_BRANCH" ] && git show-ref --verify --quiet "refs/heads/$PR_BRANCH"; then
  echo "🧹 removendo branch local residual '$PR_BRANCH'..."
  git branch -d "$PR_BRANCH" 2>/dev/null || git branch -D "$PR_BRANCH"
fi

echo "🎉 Merge concluído e repositório sincronizado."
git status -sb
