# 🧭 EPIC-0001 — Fundação e Engenharia

| Campo | Valor |
|---|---|
| **Projeto** | Sociera · PRJ-CORP-2026-0000-CRM |
| **Épico** | `EPIC-0001` — Fundação e Engenharia |
| **B-REQs atendidas** | — (enabler de habilitação) |
| **Features** | 3 enablers + ADRs — `ENABLER-0001` … `ENABLER-0003` |
| **Prioridade** | Onda 1-Must (Fase 0) |
| **Origem** | [PRD](../../PRD.md) · [rastreabilidade](../rastreabilidade.md) · [ADRs](../../../../docs/tecnico/arquitetura/adrs/INDEX.md) |
| **Status** | ✅ Revisado (2026-12-04) |

## 1. Objetivo — `[Núcleo]`

- **Problema:** sem repositório, ambientes e padrões, não há base para evoluir o produto com
  qualidade e multi-tenancy desde a primeira linha.
- **Solução:** subir o monorepo (Quarkus + React web), ambiente local (Docker Compose), CI e ADRs.
- **Impacto:** fundação de engenharia que destrava os demais épicos.

## 2. Personas de usuário — `[Enriquecimento]`

| Persona | Descrição | Necessidades neste épico |
|---|---|---|
| Time de engenharia | Devs backend/frontend e infraestrutura | Ambiente reproduzível, CI confiável e padrões claros |
| Tech lead | Responsável por arquitetura e revisão | ADRs registradas e qualidade automatizada |

## 3. Jornadas de alto nível — `[Enriquecimento]`

**Jornada 1 — Subir o ambiente local**
1. Clonar o monorepo e configurar o JDK/Node.
2. Subir PostgreSQL e Keycloak via Docker Compose.
3. Rodar backend e frontend localmente.
> 🏷️ Atende a fundação de `B-REQ-01`

**Jornada 2 — Entregar uma mudança**
1. Abrir branch e implementar a mudança.
2. Abrir PR e obter CI verde (`ci-fbso`).
3. Revisar e mergear em `develop`.
> 🏷️ Atende a fundação de `B-REQ-01`

## 4. Requisitos de negócio — `[Núcleo · opcional não-funcional]`

### Funcionais (alto nível)
- Monorepo com backend Quarkus e frontend React/TypeScript.
- Ambiente local com PostgreSQL, Keycloak e Flyway.
- Pipeline de CI (lint, testes, build, SAST) e ADRs versionadas.

### Não-funcionais / restrições (opcional)
- Stack pinada: Java 25 (Mandrel) · Quarkus · PostgreSQL 17 · Keycloak · Flyway · React 19.
- Baseline de segurança da org e nenhum segredo no código.

## 5. Métricas de sucesso — `[Enriquecimento]`

| KPI | Meta |
|---|---|
| CI verde em `develop` | 100% dos PRs |
| Ambiente local sobe do zero | — (medir no discovery) |
| Decisões arquiteturais registradas | 100% das estruturais em ADR |

## 6. Valor de negócio — `[Enriquecimento · insumo do WSJF]`

| Critério | Avaliação | Justificativa |
|---|---|---|
| Valor de negócio | Crítico | Habilita todos os épicos seguintes |
| Criticidade de tempo | Alto | Bloqueia qualquer entrega de negócio |
| Redução de risco / oportunidade | Alto | Evita retrabalho e dívida estrutural |

## 7. Features derivadas — `[Núcleo]`

| Item | Card | Status |
|---|---|---|
| `ENABLER-0001` — Repositório e estrutura monorepo | [card](../../prj-tecnico/enablers/ENABLER-0001-repositorio-estrutura.md) | ✅ Entregue |
| `ENABLER-0002` — Ambientes locais (Docker Compose) | [card](../../prj-tecnico/enablers/ENABLER-0002-ambientes-locais.md) | ✅ Entregue |
| `ENABLER-0003` — Padrões de código e CI | [card](../../prj-tecnico/enablers/ENABLER-0003-ci-github-actions.md) | ✅ Entregue |
| `ADR-001…007` — Decisões arquiteturais | [índice](../../../../docs/tecnico/arquitetura/adrs/INDEX.md) | ✅ Entregue |

## 8. Fora do escopo — `[Núcleo]`

- Kestra, mensageria dedicada e mobile (evolução — fora do MVP).
- Templates de indústria e IA.

## 9. Decisões pendentes deste documento

1. `[ ]` Versão Java (org já usa **25** — confirmar sem reabrir) e estratégia de hospedagem.
2. `[ ]` Escopo exato do CI (Quarkus + React) — no refinamento.

---

> 💡 **Rastreabilidade:** este card **aponta** para a [matriz de rastreabilidade](../rastreabilidade.md) — fonte única da cadeia B-REQ → épico → feature → story → sprint → release. Não duplicar a matriz aqui.
>
> 🔁 **Regra viva:** mudou o escopo do épico? Atualize este card + [rastreabilidade.md](../rastreabilidade.md) + [índice de épicos](README.md) + [backlog](../../../../docs/produto/backlog/BACKLOG-LIST.md) no mesmo passo.

**Fim do documento.**
