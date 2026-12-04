# 🧭 EPIC-0014 — Orquestração Kestra

| Campo | Valor |
|---|---|
| **Projeto** | Sociera · PRJ-CORP-2026-0000-CRM |
| **Épico** | `EPIC-0014` — Orquestração Kestra |
| **B-REQs atendidas** | B-REQ-10 |
| **Features** | 3 — `FEATURE-0014.0001` … `FEATURE-0014.0003` |
| **Prioridade** | Onda 3-Could (Fase 3) |
| **Origem** | [PRD](../../PRD.md) · [requisitos de negócio](../../prj-negocio/requisitos/requisitos-negocio.md) · [rastreabilidade](../rastreabilidade.md) |
| **Status** | 📝 Rascunho (2026-11-26) |

## 1. Objetivo — `[Núcleo]`

- **Problema:** processos cross-system (onboarding, aprovações, integrações) não devem ser
  codificados no domínio transacional.
- **Solução:** Kestra como camada de orquestração (fluxos YAML versionados), desacoplada do CRUD.
- **Impacto:** processos auditáveis e customizáveis sem redeploy do backend.

## 2. Personas de usuário — `[Enriquecimento]`

| Persona | Descrição | Necessidades neste épico |
|---|---|---|
| Time de engenharia | Implementa e mantém os fluxos | Orquestração versionada e auditável |
| Operação | Executa processos cross-system | Fluxos de onboarding, SLA e integração |

## 3. Jornadas de alto nível — `[Enriquecimento]`

**Jornada 1 — Orquestrar um onboarding**
1. Evento de negócio dispara o fluxo no Kestra.
2. Fluxo executa as etapas cross-system.
3. Resultado é registrado e auditável.
> 🏷️ Atende `B-REQ-10`

**Jornada 2 — Alterar um processo sem redeploy**
1. Time edita o fluxo YAML versionado.
2. Fluxo é publicado na camada de orquestração.
3. Domínio transacional permanece inalterado.
> 🏷️ Atende `B-REQ-10`

## 4. Requisitos de negócio — `[Núcleo · opcional não-funcional]`

### Funcionais (alto nível)
- Fluxos de onboarding.
- Fluxos de SLA/escalonamento.
- Fluxos cross-SaaS.

### Não-funcionais / restrições (opcional)
- Kestra orquestra, não implementa regras de domínio.
- Fluxos YAML versionados e auditáveis.

## 5. Métricas de sucesso — `[Enriquecimento]`

| KPI | Meta |
|---|---|
| Processos cross-system orquestrados | — (medir no discovery) |
| Alterações de fluxo sem redeploy do backend | 100% |
| Fluxos versionados | 100% |

## 6. Valor de negócio — `[Enriquecimento · insumo do WSJF]`

| Critério | Avaliação | Justificativa |
|---|---|---|
| Valor de negócio | Médio | Desacopla processos do domínio transacional |
| Criticidade de tempo | Baixo | Fase 3 — depende de ADR de plataforma |
| Redução de risco / oportunidade | Médio | Evita lógica de processo no core |

## 7. Features derivadas — `[Núcleo]`

| Feature | Card | Stories |
|---|---|---|
| `FEATURE-0014.0001` — Fluxos de onboarding | — *(sem card)* | — |
| `FEATURE-0014.0002` — Fluxos de SLA/escalonamento | — *(sem card)* | — |
| `FEATURE-0014.0003` — Fluxos cross-SaaS | — *(sem card)* | — |

## 8. Fora do escopo — `[Núcleo]`

- ⚠️ **MVP** — Kestra é componente novo de plataforma; **bloqueado** até ADR (PENDENCY-0003).
- Substituir o domínio transacional (Kestra orquestra, não implementa regras).

## 9. Decisões pendentes deste documento

1. `[ ]` **ADR de plataforma** para Kestra (blueprint + operação) — [PENDENCY-0003](../../pendencias.md).

---

> 💡 **Rastreabilidade:** este card **aponta** para a [matriz de rastreabilidade](../rastreabilidade.md) — fonte única da cadeia B-REQ → épico → feature → story → sprint → release. Não duplicar a matriz aqui.
>
> 🔁 **Regra viva:** mudou o escopo do épico? Atualize este card + [rastreabilidade.md](../rastreabilidade.md) + [índice de épicos](README.md) + [backlog](../../../../docs/produto/backlog/BACKLOG-LIST.md) no mesmo passo.

**Fim do documento.**
