# 🤖 AGENTS — Regras de operação (Sociera)

> Regras de trabalho **neste repositório**. A constituição da org vive na
> [`platform-standards`](https://github.com/fbso-techsolutions/platform-standards) — **linke, não
> copie**. Leia o [INTENT.md](INTENT.md) antes de qualquer coisa.

## 1. Convenções da org (obrigatórias)

- **"Promover o genérico, manter o específico."** O que é transversal sobe para `platform-standards`.
- **"Aponta, não copia."** Um documento vive em um só lugar.
- **IDs de entidades** seguem `{ENTIDADE}-{NNNN}`: [padrão](https://github.com/fbso-techsolutions/platform-standards/blob/main/standards/agile/padrao-identificacao-entidades.md).

## 2. Status e estrutura

🏗️ **Em construção** — monorepo criado (backend monólito modular Quarkus + frontend SPA React) e
CI/CD configurados (TASK-0001). Estrutura segue o padrão do `saas-materiae`, consumindo a
`platform-standards`. Frontend dividido em `frontend/web/` + `frontend/mobile/` (mobile = evolução);
`frontend/backoffice/` (futuro). `workflows/kestra/` reservado (evolução).

## 3. Onde cada coisa vive — leia conforme a tarefa

| Quando a tarefa é… | Leia | O que responde |
|---|---|---|
| Iniciar a sessão | [INTENT.md](INTENT.md) | O que é a Sociera, para onde vai |
| Visão / escopo / domínio | [docs/](docs/README.md) | Por quê, entidades, capacidades |
| Entregas (PRD, backlog, sprints) | [projects/](projects) | O que será entregue (a criar) |
| Escrever / alterar código | [platform-standards/standards/engineering/](https://github.com/fbso-techsolutions/platform-standards/tree/main/standards/engineering) · [agile/](https://github.com/fbso-techsolutions/platform-standards/tree/main/standards/agile) | Padrões de código, commits, IDs |
| Arquitetura / eventos / integrações | [platform-standards/standards/architecture/](https://github.com/fbso-techsolutions/platform-standards/tree/main/standards/architecture) | Monólito modular, Outbox/ACL, API-First |
| Dúvida de "por que X e não Y" | [docs/tecnico/arquitetura/adrs/](docs/tecnico/arquitetura/adrs/INDEX.md) | ADRs do produto — decisões e alternativas descartadas |
| Auth / dados sensíveis | [platform-standards/standards/security/SECURITY.md](https://github.com/fbso-techsolutions/platform-standards/blob/main/standards/security/SECURITY.md) | Baseline de segurança (fonte única) |

## 4. Limites

- **Não** inventar IDs, donos, datas ou escopo — usar `— (a preencher)`.
- **Não** alterar `platform-standards/` sem decisão explícita (registrar ADR/pendência).
- O plano original já foi **conformado** em `docs/` (IDs `EPIC-{NNNN}`, stack — ver §5,
  referências a `platform-standards`).
  Futuras importações seguem o mesmo processo — nunca importar cru.

## 5. Stack do código (ao implementar)

> **Fonte única (aponta, não copia):** [`docs/tecnico/arquitetura/README.md`](docs/tecnico/arquitetura/README.md) §2
> — stack, versões e distribuição do JDK. JDK exato pinado em [`.sdkmanrc`](.sdkmanrc). Deploy:
> Docker Compose (MVP) · K8s + ArgoCD + Helm (alvo SaaS).
