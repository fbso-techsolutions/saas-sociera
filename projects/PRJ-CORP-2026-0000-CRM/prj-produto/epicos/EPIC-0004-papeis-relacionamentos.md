# 🧭 EPIC-0004 — Papéis e Relacionamentos

| Campo | Valor |
|---|---|
| **Projeto** | Sociera · PRJ-CORP-2026-0000-CRM |
| **Épico** | `EPIC-0004` — Papéis e Relacionamentos |
| **B-REQs atendidas** | B-REQ-03 |
| **Features** | 2 — `FEATURE-0004.0001` · `FEATURE-0004.0002` |
| **Prioridade** | Onda 2-Should (Fase 1) |
| **Origem** | [PRD](../../PRD.md) · [requisitos de negócio](../../prj-negocio/requisitos/requisitos-negocio.md) · [domain.md](../../../../docs/tecnico/domain.md) |
| **Status** | 📝 Rascunho (2026-11-26) |

## 1. Objetivo — `[Núcleo]`

- **Problema:** um participante pode ser lead, cliente e parceiro ao mesmo tempo; sem papéis e
  relacionamentos, essa flexibilidade se perde.
- **Solução:** `PartyRole` (papéis com validade) e `Relationship` (vínculos entre parties).
- **Impacto:** representação fiel do relacionamento comercial, sem duplicar cadastro.

## 2. Personas de usuário — `[Enriquecimento]`

| Persona | Descrição | Necessidades neste épico |
|---|---|---|
| Usuário do comercial | Opera o relacionamento no dia a dia | Saber em que contexto uma Party atua |
| Gestor de relacionamento | Acompanha contas e parcerias | Visualizar vínculos e histórico de papéis |

## 3. Jornadas de alto nível — `[Enriquecimento]`

**Jornada 1 — Atribuir um papel**
1. Abrir uma Party existente.
2. Selecionar o papel (ex.: `LEAD`, `CUSTOMER`, `SUPPLIER`) e a validade.
3. Papel fica ativo e visível no histórico.
> 🏷️ Atende `B-REQ-03`

**Jornada 2 — Registrar um relacionamento**
1. Selecionar duas Parties.
2. Definir o tipo de vínculo e a vigência.
3. Vínculo fica consultável a partir de ambas.
> 🏷️ Atende `B-REQ-03`

## 4. Requisitos de negócio — `[Núcleo · opcional não-funcional]`

### Funcionais (alto nível)
- Papéis de Party com validade e histórico.
- Relacionamentos entre Parties.
- Consulta por Party e por papel.

### Não-funcionais / restrições (opcional)
- Histórico não é apagado ao encerrar um papel.
- Isolamento por tenant em todas as consultas.

## 5. Métricas de sucesso — `[Enriquecimento]`

| KPI | Meta |
|---|---|
| Parties representadas em múltiplos papéis | — (medir no discovery) |
| Papéis sem histórico de encerramento | 0 |
| Duplicação de Party por papel | 0 |

## 6. Valor de negócio — `[Enriquecimento · insumo do WSJF]`

| Critério | Avaliação | Justificativa |
|---|---|---|
| Valor de negócio | Médio | Enriquece o cadastro sem ser pré-requisito do MVP mínimo |
| Criticidade de tempo | Médio | Pode entrar depois de Parties e Deals |
| Redução de risco / oportunidade | Médio | Evita cadastros paralelos por contexto |

## 7. Features derivadas — `[Núcleo]`

| Feature | Card | Stories |
|---|---|---|
| `FEATURE-0004.0001` — Papéis de Party (PartyRole) | — (sem card) | — |
| `FEATURE-0004.0002` — Relacionamentos entre Parties | — (sem card) | — |

## 8. Fora do escopo — `[Núcleo]`

- Papéis setoriais específicos (Aluno/Contador/Reciclador) — EPIC-0015 (templates).
- Validação de hierarquias complexas de relacionamento (evolução).

## 9. Decisões pendentes deste documento

1. `[ ]` Regras de validade/encerramento de papéis (sem apagar histórico).

---

> 💡 **Rastreabilidade:** este card **aponta** para a [matriz de rastreabilidade](../rastreabilidade.md) — fonte única da cadeia B-REQ → épico → feature → story → sprint → release. Não duplicar a matriz aqui.
>
> 🔁 **Regra viva:** mudou o escopo do épico? Atualize este card + [rastreabilidade.md](../rastreabilidade.md) + [índice de épicos](README.md) + [backlog](../../../../docs/produto/backlog/BACKLOG-LIST.md) no mesmo passo.

**Fim do documento.**
