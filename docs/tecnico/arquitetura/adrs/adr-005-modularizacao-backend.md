# ADR-005 - Modularização do backend (monólito modular)

| Campo | Conteúdo |
|---|---|
| **Data / Status** | 2026-11-30 · ✅ **Decidida** |
| **Contexto** | O backend é um **monólito modular** (Java 25 + Quarkus). Era preciso formalizar a decomposição em módulos/domínios, os schemas PostgreSQL, a regra de integridade entre módulos (FK), os contratos entre domínios e a separação entre auditoria e eventos. Origem: `modularizar-ideia-0001` (ideia temporária). |
| **Decisão** | **7 módulos** (`br.com.fbso.crm.<módulo>`): `common` (kernel técnico + outbox) · `iam` (tenants/memberships; users/roles no Keycloak) · `parties` (Party Model) · `pipeline` (pipelines/deals) · `activities` (tarefas/timeline) · `audit` (audit_log) · `automation` (Fase 2).<br>**Schema PostgreSQL por domínio**; **FK só intra-módulo**, entre módulos = **UUID sem FK** (validação via contrato).<br>**Contratos** em pacote `api` (interface + record/DTO) + eventos via **Outbox** (tabela `outbox_events` + scheduler, sem broker — ADR-004).<br>**Auditoria ≠ Outbox**: `audit.audit_log` (compliance) e `outbox_events` (integração).<br>**Lead = Party**; gera **Deal** quando há "interesse".<br>**RLS**: `tenant_id UUID` (claim Keycloak), variável `app.current_tenant_id`, política PERMISSIVE, `SET LOCAL`. |
| **Justificativa** | Baixo acoplamento entre domínios (referência por ID/contrato, sem JOIN cross-domain); dono claro de cada tabela (schema); alinhado com ADR-002 (multi-tenant) e ADR-004 (outbox). |
| **Consequências** | Scaffold Maven multi-módulo; Flyway organizado por schema; Keycloak injeta `tenant_id` (UUID) no JWT; módulo `automation` nasce como pasta + README (Fase 2). |
| **Alternativas rejeitadas** | **CDC/trigger como fonte de eventos** (conflita com ADR-004 — outbox explícito no app); **auditoria como fonte de eventos** (mistura compliance com integração); **módulo único** (acopla tudo); **broker no MVP** (ADR-004 adia Kafka/RabbitMQ). |
| **Rastreio** | [arquitetura](../README.md) §2/§4 · `modularizar-ideia-0001` (ideia de origem) |
| **Assinatura** | Tech lead (Romeu Augusto) + Arquiteto de Soluções (Ricardo David) · 2026-11-30 |
