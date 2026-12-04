# 🧭 EPIC-0016 — IA aplicada ao CRM

| Campo | Valor |
|---|---|
| **Projeto** | Sociera · PRJ-CORP-2026-0000-CRM |
| **Épico** | `EPIC-0016` — IA aplicada ao CRM |
| **B-REQs atendidas** | B-REQ-11 |
| **Features** | 2 — `FEATURE-0016.0001` · `FEATURE-0016.0002` |
| **Prioridade** | Pós-tração |
| **Origem** | [PRD](../../PRD.md) · [requisitos de negócio](../../prj-negocio/requisitos/requisitos-negocio.md) · [rastreabilidade](../rastreabilidade.md) |
| **Status** | 📝 Rascunho (2026-11-26) |

## 1. Objetivo — `[Núcleo]`

- **Problema:** o comercial perde tempo qualificando, resumindo e enriquecendo dados manualmente.
- **Solução:** qualificação de leads, resumo de atendimentos e enriquecimento de dados (CNPJ) com
  assistência de IA.
- **Impacto:** eficiência operacional do time comercial.

## 2. Personas de usuário — `[Enriquecimento]`

| Persona | Descrição | Necessidades neste épico |
|---|---|---|
| Usuário do comercial | Qualifica e acompanha leads | Priorização e enriquecimento assistidos |
| Analista de atendimento | Resume e registra interações | Resumo automático com supervisão humana |

## 3. Jornadas de alto nível — `[Enriquecimento]`

**Jornada 1 — Qualificar um lead**
1. Lead chega ao CRM.
2. IA sugere a qualificação com base nos dados.
3. Usuário revisa e decide (supervisão humana).
> 🏷️ Atende `B-REQ-11`

**Jornada 2 — Resumir e enriquecer dados**
1. Usuário abre um atendimento ou cadastro.
2. IA sugere resumo/enriquecimento (ex.: CNPJ).
3. Usuário valida antes de persistir.
> 🏷️ Atende `B-REQ-11`

## 4. Requisitos de negócio — `[Núcleo · opcional não-funcional]`

### Funcionais (alto nível)
- Qualificação assistida de leads.
- Resumo e enriquecimento de dados.

### Não-funcionais / restrições (opcional)
- IA com supervisão humana e rastreabilidade.
- Política de dados (LGPD) para uso de IA.

## 5. Métricas de sucesso — `[Enriquecimento]`

| KPI | Meta |
|---|---|
| Leads qualificados com apoio de IA | — (medir após operação) |
| Resumos aceitos pelo usuário | — (medir após operação) |
| Sugestões de IA sem supervisão | 0 |

## 6. Valor de negócio — `[Enriquecimento · insumo do WSJF]`

| Critério | Avaliação | Justificativa |
|---|---|---|
| Valor de negócio | Médio | Ganho de eficiência operacional |
| Criticidade de tempo | Baixo | Pós-tração |
| Redução de risco / oportunidade | Médio | Diferencia a experiência comercial |

## 7. Features derivadas — `[Núcleo]`

| Feature | Card | Stories |
|---|---|---|
| `FEATURE-0016.0001` — Qualificação assistida de leads | — *(sem card)* | — |
| `FEATURE-0016.0002` — Resumo e enriquecimento de dados | — *(sem card)* | — |

## 8. Fora do escopo — `[Núcleo]`

- IA sem supervisão/rastreabilidade (introduzir depois, com avaliação e controles).
- Automações que substituam decisão humana no funil.

## 9. Decisões pendentes deste documento

1. `[ ]` Motor de IA e política de dados (LGPD) — evolução.

---

> 💡 **Rastreabilidade:** este card **aponta** para a [matriz de rastreabilidade](../rastreabilidade.md) — fonte única da cadeia B-REQ → épico → feature → story → sprint → release. Não duplicar a matriz aqui.
>
> 🔁 **Regra viva:** mudou o escopo do épico? Atualize este card + [rastreabilidade.md](../rastreabilidade.md) + [índice de épicos](README.md) + [backlog](../../../../docs/produto/backlog/BACKLOG-LIST.md) no mesmo passo.

**Fim do documento.**
