# 🧭 EPIC-0003 — Cadastro de Parties

| Campo | Valor |
|---|---|
| **Projeto** | Sociera · PRJ-CORP-2026-0000-CRM |
| **Épico** | `EPIC-0003` — Cadastro de Parties |
| **B-REQs atendidas** | B-REQ-02 |
| **Features** | 3 — `FEATURE-0003.0001` … `FEATURE-0003.0003` |
| **Prioridade** | Onda 1-Must (Fase 1) |
| **Origem** | [PRD](../../PRD.md) · [requisitos de negócio](../../prj-negocio/requisitos/requisitos-negocio.md) · [domain.md](../../../../docs/tecnico/domain.md) |
| **Status** | 📝 Rascunho — Sprint 2 (2026-12-04) |

## 1. Objetivo — `[Núcleo]`

- **Problema:** cadastros isolados e rígidos por tipo (cliente/lead/fornecedor) impedem representar
  o mesmo participante em vários contextos e geram duplicação.
- **Solução:** entidade única `Party` (PF/PJ) com atributos customizados (JSONB) e busca/filtros.
- **Impacto:** cadastro consistente e reutilizável em todo o relacionamento.

## 2. Personas de usuário — `[Enriquecimento]`

| Persona | Descrição | Necessidades neste épico |
|---|---|---|
| Usuário do comercial | Operador que cadastra e consulta contatos | Cadastro rápido, sem duplicidade e com busca |
| Administrador do tenant | Responsável pela qualidade do cadastro | Padronização e unicidade dos identificadores |

## 3. Jornadas de alto nível — `[Enriquecimento]`

**Jornada 1 — Cadastrar uma Party**
1. Informar tipo (PF/PJ), nome, identificador fiscal e contato.
2. Sistema valida e verifica duplicidade no tenant.
3. Party é criada e fica disponível para papéis e deals.
> 🏷️ Atende `B-REQ-02`

**Jornada 2 — Encontrar uma Party**
1. Buscar por nome, documento ou e-mail.
2. Filtrar por tipo e atributos.
3. Abrir o cadastro para edição ou uso no funil.
> 🏷️ Atende `B-REQ-02`

## 4. Requisitos de negócio — `[Núcleo · opcional não-funcional]`

### Funcionais (alto nível)
- Cadastro único de Party (PF/PJ) com CRUD.
- Busca, filtros e atributos customizados (JSONB).
- Unicidade de identificador fiscal por tenant (política a confirmar).

### Não-funcionais / restrições (opcional)
- Isolamento por tenant (aplicação + RLS).
- Sem PII em logs; validação de CPF/CNPJ e e-mail.

## 5. Métricas de sucesso — `[Enriquecimento]`

| KPI | Meta |
|---|---|
| Duplicidade de cadastro no tenant | 0 |
| Cobertura de testes de isolamento | 100% dos fluxos de Party |
| Tempo de cadastro | — (medir no discovery) |

## 6. Valor de negócio — `[Enriquecimento · insumo do WSJF]`

| Critério | Avaliação | Justificativa |
|---|---|---|
| Valor de negócio | Alto | Entidade base de todo o relacionamento |
| Criticidade de tempo | Alto | Bloqueia leads, papéis, pipeline e deals |
| Redução de risco / oportunidade | Alto | Elimina duplicação e retrabalho de cadastro |

## 7. Features derivadas — `[Núcleo]`

| Feature | Card | Stories |
|---|---|---|
| `FEATURE-0003.0001` — Cadastro de Parties | [card](../features/FEATURE-0003.0001-cadastro-parties.md) | [US-0006](../user-stories/US-FEAT-0003.0001-0006-cadastro-parties.md) |
| `FEATURE-0003.0002` — Busca e filtros | — (sem card) | — |
| `FEATURE-0003.0003` — Atributos JSONB | — (sem card) | — |

## 8. Fora do escopo — `[Núcleo]`

- Papéis e relacionamentos (EPIC-0004).
- Campos customizados como substituto do modelo relacional (só extensibilidade).

## 9. Decisões pendentes deste documento

1. ✅ Unicidade de identificadores fiscais por tenant aprovada (2026-12-04) — [domain.md](../../../../docs/tecnico/domain.md).
2. `[ ]` Campos mínimos obrigatórios por tipo (`INDIVIDUAL` × `ORGANIZATION`) — refinamento com PM/PO.

---

> 💡 **Rastreabilidade:** este card **aponta** para a [matriz de rastreabilidade](../rastreabilidade.md) — fonte única da cadeia B-REQ → épico → feature → story → sprint → release. Não duplicar a matriz aqui.
>
> 🔁 **Regra viva:** mudou o escopo do épico? Atualize este card + [rastreabilidade.md](../rastreabilidade.md) + [índice de épicos](README.md) + [backlog](../../../../docs/produto/backlog/BACKLOG-LIST.md) no mesmo passo.

**Fim do documento.**
