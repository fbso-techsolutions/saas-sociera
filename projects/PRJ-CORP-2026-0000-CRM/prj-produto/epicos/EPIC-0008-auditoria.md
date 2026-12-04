# 🧭 EPIC-0008 — Auditoria

| Campo | Valor |
|---|---|
| **Projeto** | Sociera · PRJ-CORP-2026-0000-CRM |
| **Épico** | `EPIC-0008` — Auditoria |
| **B-REQs atendidas** | B-REQ-07 |
| **Features** | 1 — `FEATURE-0008.0001` |
| **Prioridade** | Onda 1-Must (Fase 1) |
| **Origem** | [PRD](../../PRD.md) · [requisitos de negócio](../../prj-negocio/requisitos/requisitos-negocio.md) · [rastreabilidade](../rastreabilidade.md) |
| **Status** | 📝 Rascunho (2026-11-26) |

## 1. Objetivo — `[Núcleo]`

- **Problema:** operações relevantes (mudança de etapa, alteração de cadastro) precisam ser
  rastreáveis e imutáveis para governança e LGPD.
- **Solução:** registro de auditoria com `ator_id`, imutável, vinculado ao tenant.
- **Impacto:** trilha de auditoria como fonte de confiança e conformidade.

## 2. Personas de usuário — `[Enriquecimento]`

| Persona | Descrição | Necessidades neste épico |
|---|---|---|
| Gestor/governança | Responsável por compliance e auditoria | Consultar quem fez o quê e quando |
| Jurídico/LGPD | Avalia tratamento de dados | Garantia de imutabilidade e rastreabilidade |

## 3. Jornadas de alto nível — `[Enriquecimento]`

**Jornada 1 — Registrar uma operação relevante**
1. Usuário executa uma ação auditável.
2. Sistema grava o evento com ator, tenant e timestamp.
3. Registro fica imutável.
> 🏷️ Atende `B-REQ-07`

**Jornada 2 — Consultar a trilha**
1. Gestor filtra por tenant, ator ou período.
2. Sistema retorna os registros.
3. Evidência sustenta a auditoria.
> 🏷️ Atende `B-REQ-07`

## 4. Requisitos de negócio — `[Núcleo · opcional não-funcional]`

### Funcionais (alto nível)
- Audit log com `ator_id`, tenant e timestamp.
- Registro imutável das operações relevantes.
- Consulta da trilha por filtros.

### Não-funcionais / restrições (opcional)
- Imutabilidade (sem update/delete).
- Política de retenção/anonimização a definir com jurídico (LGPD).

## 5. Métricas de sucesso — `[Enriquecimento]`

| KPI | Meta |
|---|---|
| Operações críticas auditadas | 100% |
| Registros alterados/apagados | 0 |
| Cobertura da trilha por tenant | 100% |

## 6. Valor de negócio — `[Enriquecimento · insumo do WSJF]`

| Critério | Avaliação | Justificativa |
|---|---|---|
| Valor de negócio | Alto | Requisito de governança e LGPD |
| Criticidade de tempo | Médio | Pode evoluir após o núcleo transacional |
| Redução de risco / oportunidade | Alto | Reduz risco jurídico e de confiança |

## 7. Features derivadas — `[Núcleo]`

| Feature | Card | Stories |
|---|---|---|
| `FEATURE-0008.0001` — Audit Log imutável | — (sem card) | — |

## 8. Fora do escopo — `[Núcleo]`

- Retenção/anonimização automática (política — evolui com LGPD).
- Dashboards de auditoria (evolução).

## 9. Decisões pendentes deste documento

1. `[ ]` Política de retenção/exclusão de dados pessoais (LGPD) — com jurídico.

---

> 💡 **Rastreabilidade:** este card **aponta** para a [matriz de rastreabilidade](../rastreabilidade.md) — fonte única da cadeia B-REQ → épico → feature → story → sprint → release. Não duplicar a matriz aqui.
>
> 🔁 **Regra viva:** mudou o escopo do épico? Atualize este card + [rastreabilidade.md](../rastreabilidade.md) + [índice de épicos](README.md) + [backlog](../../../../docs/produto/backlog/BACKLOG-LIST.md) no mesmo passo.

**Fim do documento.**
