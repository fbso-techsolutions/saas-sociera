# 🧭 EPIC-0015 — Extensões de Domínio

| Campo | Valor |
|---|---|
| **Projeto** | Sociera · PRJ-CORP-2026-0000-CRM |
| **Épico** | `EPIC-0015` — Extensões de Domínio |
| **B-REQs atendidas** | B-REQ-11 |
| **Features** | 2 — `FEATURE-0015.0001` · `FEATURE-0015.0002` |
| **Prioridade** | Pós-tração |
| **Origem** | [PRD](../../PRD.md) · [requisitos de negócio](../../prj-negocio/requisitos/requisitos-negocio.md) · [rastreabilidade](../rastreabilidade.md) |
| **Status** | 📝 Rascunho (2026-11-26) |

## 1. Objetivo — `[Núcleo]`

- **Problema:** vender "mais um CRM genérico" tem pouco diferencial; o valor está em pacotes
  setoriais prontos.
- **Solução:** templates de indústria (saúde, financeiro, varejo…) e configurações por vertical,
  inspirados em FIBO/ARTS/BIAN/ACORD.
- **Impacto:** diferencial competitivo para comercialização SaaS (Fase 4).

## 2. Personas de usuário — `[Enriquecimento]`

| Persona | Descrição | Necessidades neste épico |
|---|---|---|
| Cliente de um setor | Empresa de saúde, financeiro ou varejo | Pacote setorial pronto para uso |
| Time de produto | Empacota e mantém os templates | Configuração por vertical reaproveitável |

## 3. Jornadas de alto nível — `[Enriquecimento]`

**Jornada 1 — Adotar um template setorial**
1. Cliente escolhe o template da sua indústria.
2. Configuração por vertical é aplicada.
3. CRM já nasce aderente ao setor.
> 🏷️ Atende `B-REQ-11`

**Jornada 2 — Manter um template**
1. Time de produto atualiza o pacote setorial.
2. Template é versionado e publicado.
3. Clientes existentes podem adotar a nova versão.
> 🏷️ Atende `B-REQ-11`

## 4. Requisitos de negócio — `[Núcleo · opcional não-funcional]`

### Funcionais (alto nível)
- Templates de indústria.
- Configurações por vertical.

### Não-funcionais / restrições (opcional)
- Referência seletiva a FIBO/ARTS/BIAN/ACORD.
- Sem implementar os frameworks setoriais integralmente.

## 5. Métricas de sucesso — `[Enriquecimento]`

| KPI | Meta |
|---|---|
| Templates de indústria disponíveis | — (após tração) |
| Adoção de templates por clientes | — (medir após operação) |
| Configurações por vertical reutilizadas | — (medir após operação) |

## 6. Valor de negócio — `[Enriquecimento · insumo do WSJF]`

| Critério | Avaliação | Justificativa |
|---|---|---|
| Valor de negócio | Médio | Diferencia o produto por setor |
| Criticidade de tempo | Baixo | Pós-tração |
| Redução de risco / oportunidade | Médio | Acelera a adoção em verticais |

## 7. Features derivadas — `[Núcleo]`

| Feature | Card | Stories |
|---|---|---|
| `FEATURE-0015.0001` — Templates de indústria | — *(sem card)* | — |
| `FEATURE-0015.0002` — Configurações por vertical | — *(sem card)* | — |

## 8. Fora do escopo — `[Núcleo]`

- Implementar os frameworks setoriais integralmente (referência seletiva).
- IA aplicada (EPIC-0016).

## 9. Decisões pendentes deste documento

1. `[ ]` Primeiro template de indústria (após tração).

---

> 💡 **Rastreabilidade:** este card **aponta** para a [matriz de rastreabilidade](../rastreabilidade.md) — fonte única da cadeia B-REQ → épico → feature → story → sprint → release. Não duplicar a matriz aqui.
>
> 🔁 **Regra viva:** mudou o escopo do épico? Atualize este card + [rastreabilidade.md](../rastreabilidade.md) + [índice de épicos](README.md) + [backlog](../../../../docs/produto/backlog/BACKLOG-LIST.md) no mesmo passo.

**Fim do documento.**
