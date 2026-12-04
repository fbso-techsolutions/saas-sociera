# 🧭 EPIC-0013 — Integração Vertical (primeiro SaaS)

| Campo | Valor |
|---|---|
| **Projeto** | Sociera · PRJ-CORP-2026-0000-CRM |
| **Épico** | `EPIC-0013` — Integração Vertical (primeiro SaaS) |
| **B-REQs atendidas** | B-REQ-09 |
| **Features** | 3 — `FEATURE-0013.0001` … `FEATURE-0013.0003` |
| **Prioridade** | Onda 3-Could (Fase 3) |
| **Origem** | [PRD](../../PRD.md) · [requisitos de negócio](../../prj-negocio/requisitos/requisitos-negocio.md) · [rastreabilidade](../rastreabilidade.md) |
| **Status** | 📝 Rascunho (2026-11-26) |

## 1. Objetivo — `[Núcleo]`

- **Problema:** o CRM deve virar o hub de relacionamento dos SaaS, mas é preciso validar com **um**
  primeiro produto antes de escalar.
- **Solução:** escolher o primeiro SaaS (Mercator ou Fiscalia), definir contrato, sincronizar
  clientes e gerar oportunidades/atividades automáticas.
- **Impacto:** prova real do "One Core, Multiple Verticals".

## 2. Personas de usuário — `[Enriquecimento]`

| Persona | Descrição | Necessidades neste épico |
|---|---|---|
| Time do SaaS vertical | Produto a ser integrado ao CRM | Contrato e sincronização de clientes |
| Usuário do comercial | Opera o relacionamento | Clientes e oportunidades vindos do SaaS integrado |

## 3. Jornadas de alto nível — `[Enriquecimento]`

**Jornada 1 — Integrar o primeiro SaaS**
1. Selecionar o SaaS (Mercator ou Fiscalia) e definir o contrato.
2. Sincronizar os clientes para o CRM.
3. Validar a integração ponta a ponta.
> 🏷️ Atende `B-REQ-09`

**Jornada 2 — Gerar oportunidades/atividades**
1. Evento do SaaS integrado chega ao CRM.
2. CRM cria a oportunidade/atividade correspondente.
3. Comercial acompanha no funil.
> 🏷️ Atende `B-REQ-09`

## 4. Requisitos de negócio — `[Núcleo · opcional não-funcional]`

### Funcionais (alto nível)
- Seleção do SaaS e contrato de integração.
- Sincronização de clientes.
- Geração de oportunidades/atividades automáticas.

### Não-funcionais / restrições (opcional)
- Integração com **um** SaaS primeiro (rolling wave).
- Reuso dos eventos/webhooks do EPIC-0012.

## 5. Métricas de sucesso — `[Enriquecimento]`

| KPI | Meta |
|---|---|
| Clientes do SaaS sincronizados | — (medir no discovery) |
| Oportunidades/atividades geradas automaticamente | — (medir após operação) |
| Integração validada ponta a ponta | 1 SaaS |

## 6. Valor de negócio — `[Enriquecimento · insumo do WSJF]`

| Critério | Avaliação | Justificativa |
|---|---|---|
| Valor de negócio | Alto | Prova o modelo "One Core, Multiple Verticals" |
| Criticidade de tempo | Baixo | Fase 3 — depende do núcleo e dos eventos |
| Redução de risco / oportunidade | Alto | Valida a estratégia antes de escalar |

## 7. Features derivadas — `[Núcleo]`

| Feature | Card | Stories |
|---|---|---|
| `FEATURE-0013.0001` — Seleção do SaaS + contrato de integração | — *(sem card)* | — |
| `FEATURE-0013.0002` — Sincronização de clientes | — *(sem card)* | — |
| `FEATURE-0013.0003` — Oportunidades/atividades automáticas | — *(sem card)* | — |

## 8. Fora do escopo — `[Núcleo]`

- Integrar todos os SaaS de uma vez (rolling wave).
- Fluxos Kestra de orquestração (EPIC-0014).

## 9. Decisões pendentes deste documento

1. `[ ]` Primeiro SaaS a integrar (Mercator ou Fiscalia) — [PENDENCY (a registrar)](../../pendencias.md).

---

> 💡 **Rastreabilidade:** este card **aponta** para a [matriz de rastreabilidade](../rastreabilidade.md) — fonte única da cadeia B-REQ → épico → feature → story → sprint → release. Não duplicar a matriz aqui.
>
> 🔁 **Regra viva:** mudou o escopo do épico? Atualize este card + [rastreabilidade.md](../rastreabilidade.md) + [índice de épicos](README.md) + [backlog](../../../../docs/produto/backlog/BACKLOG-LIST.md) no mesmo passo.

**Fim do documento.**
