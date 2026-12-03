# ⚙️ TASK-0001 — Estrutura do monorepo (bases Quarkus + React)

| Campo | Valor |
|---|---|
| **Origem** | [ENABLER-0001 — Repositório e estrutura](../enablers/ENABLER-0001-repositorio-estrutura.md) |
| **Projeto** | Sociera by FBSO · PRJ-CORP-2026-0000-CRM |
| **Sprint** | [Sprint 1 — Fundação e Multi-tenancy](../../prj-produto/sprints/sprint-0001-fundacao-multi-tenancy.md) |
| **Dono** | Romeu Augusto |
| **Esforço** | 4h |
| **Depende de** | — |

## 1. Objetivo

Criar a estrutura do monorepo e as bases compiláveis de backend (Quarkus) e frontend (React+Vite).

## 2. O que implementar/entregar

- Criar `backend/` (Quarkus + pom, módulos) e `frontend/web/` (Vite + React + TS).
- Adicionar `.gitignore`, READMEs de pasta e convenções referenciando a platform-standards.

## 3. Critério de saída

- [x] `mvn -q compile` (backend) e `npm install && npm run typecheck` (frontend) passam do zero.

## 4. Execução (log)

| Data | Ação/Comando | Resultado esperado | Resultado obtido |
|---|---|---|---|
| 2026-12-01 | backend Quarkus 4 multi-módulo (9 módulos) + frontend React/Vite/TS + Maven Wrapper | estrutura compila | ✅ |
| 2026-12-01 | `./mvnw -B compile` | BUILD SUCCESS | ✅ 9 módulos |
| 2026-12-01 | `npm install && npm run typecheck` | deps + typecheck OK | ✅ |

**Decisões/desvios:** Quarkus **4.0.1** (plataforma mais recente; a CLI 3.40.1.1 é só o gerenciador) · `@vitejs/plugin-react-swc` (compatível com Vite 8) · módulos vazios precisam de `package-info.java` (senão o `quarkus:generate-code` falha com "target/classes does not exist").

## 5. Runbook

### 5.1 Validar (compilar do zero)

```bash
cd backend
./mvnw -B compile          # backend — 9 módulos, BUILD SUCCESS

cd ../frontend/web
npm ci                     # ou npm install (1ª vez)
npm run typecheck          # frontend — typecheck OK
```
