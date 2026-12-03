# ADR-006 - Arquitetura do frontend (SPA única + backoffice separado)

| Campo | Conteúdo |
|---|---|
| **Data / Status** | 2026-11-30 · ✅ **Decidida** |
| **Contexto** | Era preciso definir se o frontend da Sociera seria um único app ou apps independentes por papel (vendas, atendimento, gestão, administrativo/backoffice). |
| **Decisão** | **SPA única do CRM** (`frontend/web/`) para todas as capacidades do produto — vendas, atendimento, gestão, tarefas, pipeline — separadas internamente por **módulos lazy + RBAC**.<br>**Backoffice SaaS** (administração de tenants/acessos/billing) como **app separado**, só quando o requisito surgir.<br>`frontend/mobile/` (React Native) segue **reservado** (evolução). |
| **Justificativa** | Capacidades do CRM operam sobre o mesmo domínio (Party/Deal/Activity) e a mesma audiência (time do tenant) — são **papéis**, não produtos. O backoffice é **outra audiência** (FBSO, operadora) e **outra fronteira de segurança**. Alinha com o monólito modular do backend (ADR-005) e com o `portal-fbso` (SPA única). |
| **Consequências** | `frontend/web/` = SPA React + TS + Vite (módulos lazy + RBAC); `frontend/backoffice/` nasce quando houver requisito; design system e API client compartilhados (futuro `lib-*`). |
| **Alternativas rejeitadas** | **SPAs independentes por papel** (duplicação + fricção de usuário + custo alto com 1 dev); **micro-frontends** (over-engineering para o MVP); **SPA única incluindo backoffice** (fronteira de segurança borrada entre tenant e operador). |
| **Rastreio** | [arquitetura](../README.md) §2 · [ADR-005](adr-005-modularizacao-backend.md) |
| **Assinatura** | Tech lead (Romeu Augusto) + Arquiteto de Soluções (Ricardo David) · 2026-11-30 |
