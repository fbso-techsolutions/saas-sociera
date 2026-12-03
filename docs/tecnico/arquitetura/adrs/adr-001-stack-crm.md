# ADR-001 - Stack da Sociera (Java 25.0.4.1 · PostgreSQL 17+ · Keycloak · Flyway)

| Campo | Conteúdo |
|---|---|
| **Data / Status** | 2026-11-26 · ✅ **Decidida** |
| **Contexto** | O plano de implementação inicial e a sugestão `0001` deixaram a stack em aberto (Java "21 ou 25", PostgreSQL "16+", "Keycloak ou Auth0"). A org já padronizou a stack nos demais SaaS (`saas-materiae`) e em `platform-standards`. |
| **Decisão** | Adotar a stack da org, **sem reabrir**: **Java 25.0.4.1** + Quarkus (**Mandrel** — GraalVM, pin em `.sdkmanrc`) · **PostgreSQL 17+** (RLS) · **Flyway** · React + TypeScript (web) · **Keycloak auto-hospedado**. |
| **Justificativa** | Consistência com `saas-materiae` e `platform-standards`; Java 25 já é o padrão da org (não há ganho em regredir para 21); PostgreSQL 17+ com RLS atende o isolamento multi-tenant; Flyway é o padrão de migração; Keycloak auto-hospedado evita custo por usuário (MAU) ao escalar. |
| **Consequências** | Fase 0/1 seguem a stack da org; sem bifurcação de runtime/migração/identidade entre produtos. JDK único (máquinas + CI + nativo + security + Sonar) em **Mandrel 25.0.4.1**. |
| **Alternativas rejeitadas** | **Java 21 LTS** (sugestão 0001): regressão ao padrão da org; **PostgreSQL 16** (sugestão 0001): abaixo do padrão org; **Auth0**: custo por MAU e divergência do Keycloak auto-hospedado. |
| **Rastreio** | [AGENTS.md §5](../../../../AGENTS.md) · [arquitetura](../README.md) · [`.sdkmanrc`](../../../../.sdkmanrc) · [ADR-013 (platform-standards)](https://github.com/fbso-techsolutions/platform-standards/blob/main/governance/adrs/adr-013-distribuicao-java-mandrel.md) |
| **Assinatura** | Tech lead (Romeu Augusto) + Arquiteto de Soluções (Ricardo David) · 2026-11-26 |
