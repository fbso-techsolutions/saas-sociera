# 🧭 EPIC-0009 — Ingestão de Leads do Portal

| Campo | Valor |
|---|---|
| **Projeto** | Sociera · PRJ-CORP-2026-0000-CRM |
| **Épico** | `EPIC-0009` — Ingestão de Leads do Portal |
| **B-REQs atendidas** | B-REQ-06 |
| **Features** | 3 — `FEATURE-0009.0001` … `FEATURE-0009.0003` |
| **Prioridade** | Onda 1-Must (Fase 1) |
| **Origem** | [PRD](../../PRD.md) · [requisitos de negócio](../../prj-negocio/requisitos/requisitos-negocio.md) · [rastreabilidade](../rastreabilidade.md) |
| **Status** | 📝 Rascunho — Sprint 2 (2026-12-04) |

## 1. Objetivo — `[Núcleo]`

- **Problema:** o portal captura leads, mas não há para onde fluírem — a integração
  [FEATURE-0006.0003](https://github.com/fbso-techsolutions/portal-fbso) fica travada.
- **Solução:** contrato de solução (OpenAPI + SDK + webhook) de ingestão de leads, com mapeamento
  de campos e origem de aquisição (`source`/`medium`/`campaign`).
- **Impacto:** desbloqueia a Release 2 do portal e inicia o funil comercial automaticamente.

## 2. Personas de usuário — `[Enriquecimento]`

| Persona | Descrição | Necessidades neste épico |
|---|---|---|
| Time do portal (portal-fbso) | Consumidor do contrato de ingestão | Contrato estável, documentado e versionado |
| Usuário do comercial | Recebe e trabalha os leads | Lead chega completo, com origem e sem duplicidade |

## 3. Jornadas de alto nível — `[Enriquecimento]`

**Jornada 1 — Enviar um lead do portal**
1. Visitante preenche o formulário no portal.
2. Portal envia o lead para o endpoint de ingestão (com `Idempotency-Key`).
3. Lead é persistido como Party (`LEAD`) com a origem de aquisição.
> 🏷️ Atende `B-REQ-06`

**Jornada 2 — Trabalhar o lead no CRM**
1. Usuário do comercial consulta os leads recebidos.
2. Confere contato, interesse e origem.
3. Dá sequência no funil comercial.
> 🏷️ Atende `B-REQ-06`

## 4. Requisitos de negócio — `[Núcleo · opcional não-funcional]`

### Funcionais (alto nível)
- Contrato de solução (OpenAPI + SDK + webhook) de ingestão de leads.
- Endpoint de ingestão com idempotência e retry.
- Mapeamento de campos do formulário e persistência da origem de aquisição.

### Não-funcionais / restrições (opcional)
- Contrato versionado (SemVer); mudança breaking exige nova versão.
- Guardrail de eventos (Outbox) e idempotência no consumo.

## 5. Métricas de sucesso — `[Enriquecimento]`

| KPI | Meta |
|---|---|
| Leads do portal persistidos sem perda | 100% |
| Duplicidade por reenvio | 0 |
| Lead com origem (`source`/`medium`/`campaign`) preenchida | 100% |

## 6. Valor de negócio — `[Enriquecimento · insumo do WSJF]`

| Critério | Avaliação | Justificativa |
|---|---|---|
| Valor de negócio | Alto | Alimenta o funil comercial automaticamente |
| Criticidade de tempo | Alto | Desbloqueia a Release 2 do portal |
| Redução de risco / oportunidade | Médio | Elimina digitação manual e perda de lead |

## 7. Features derivadas — `[Núcleo]`

| Feature | Card | Stories |
|---|---|---|
| `FEATURE-0009.0001` — Contrato de solução | [card](../features/FEATURE-0009.0001-contrato-solucao-lead.md) | [US-0007](../user-stories/US-FEAT-0009.0001-0007-contrato-ingestao-leads.md) |
| `FEATURE-0009.0002` — Endpoint de ingestão | [card](../features/FEATURE-0009.0002-endpoint-ingestao-lead.md) | [US-0008](../user-stories/US-FEAT-0009.0002-0008-endpoint-ingestao-lead.md) |
| `FEATURE-0009.0003` — Mapeamento de campos e origem | [card](../features/FEATURE-0009.0003-mapeamento-campos-origem.md) | [US-0009](../user-stories/US-FEAT-0009.0003-0009-mapeamento-campos-origem.md) |

## 8. Fora do escopo — `[Núcleo]`

- Outbound/marketing (fora do CRM).
- Enriquecimento de leads por IA (EPIC-0016 — evolução).

## 9. Decisões pendentes deste documento

1. ✅ Schema do lead (campos 1:1 com o formulário do portal) e origem (texto livre + catálogo) — aprovados em 2026-12-04 — [contrato](../../../../docs/tecnico/arquitetura/integracoes/contratos/openapi-ingestao-leads.yaml).
2. ✅ Idempotência (chave obrigatória, retenção 7 dias) e dedup por e-mail (`ASSOCIATED`, sem 409) — aprovadas em 2026-12-04 — [integração §5/§6](../../../../docs/tecnico/arquitetura/integracoes/integracao-ingestao-leads.md).

---

> 💡 **Rastreabilidade:** este card **aponta** para a [matriz de rastreabilidade](../rastreabilidade.md) — fonte única da cadeia B-REQ → épico → feature → story → sprint → release. Não duplicar a matriz aqui.
>
> 🔁 **Regra viva:** mudou o escopo do épico? Atualize este card + [rastreabilidade.md](../rastreabilidade.md) + [índice de épicos](README.md) + [backlog](../../../../docs/produto/backlog/BACKLOG-LIST.md) no mesmo passo.

**Fim do documento.**
