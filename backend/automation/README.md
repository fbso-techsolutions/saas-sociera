# 🤖 Automation — Fase 2 (reservado)

> **Objetivo (futuro):** regras disparadas por eventos de domínio, webhooks e notificações.
> Consome a tabela compartilhada `outbox_events` (escrita pelos domínios na mesma transação —
> ADR-004) e aciona ações em outros domínios via serviço público (`api`).

**Não faz parte do MVP.** O MVP cobre apenas o Outbox (relay + scheduler + webhook) no módulo
`common`; `automation_rules`, `webhook_endpoints` e `execution_logs` entram na Fase 2.

Fluxo previsto (Fase 2):

1. Um domínio publica um evento (ex.: `deal.stage_changed`) gravando em `outbox_events`.
2. O consumidor `automation` lê o evento e verifica se há regra ativa para o tipo.
3. Aciona a ação configurada (ex.: criar tarefa em `activities` via `ActivityCommandApi`).
