# Sociera by FBSO

> **Sociera — relacionamento, vendas e atendimento do ecossistema.**

SaaS CRM multi-tenant. Núcleo de relacionamento (pessoas, organizações, papéis), funil
comercial e, em evolução, atendimento (tickets/SLA). Primeira validação: operação comercial da
**FBSO Tech Services**; em seguida, hub de relacionamento e integração dos SaaS (**Educatio**,
**Fiscalia**, **Mercator**, **Materiae**).

## Status

🏗️ **Em construção** — monorepo criado (backend monólito modular + frontend SPA) e CI/CD
configurados (TASK-0001). Sprint 1 em andamento. Fonte de produto: [`docs/`](docs/README.md).

## Onde está o quê

| Caminho | Conteúdo |
|---|---|
| [docs/](docs) | **Produto** — visão, negócio, domínio, arquitetura, segurança (persistente) |
| [projects/](projects) | **Projetos** — um folder por entrega (PRD → negócio → produto → técnico) |
| [backend/](backend) | Backend Quarkus 4 (monólito modular — common, iam, parties, pipeline, activities, audit, automation, app) |
| [frontend/web/](frontend/web) | Frontend web React SPA (vendas + atendimento + gestão) |
| [frontend/mobile/](frontend/mobile) | Frontend mobile React Native (evolução — reservado) |
| [workflows/kestra/](workflows/kestra) | Fluxos de orquestração Kestra (evolução — reservado) |
| [infra/](infra) | docker-compose (MVP) + helm + keycloak |

## Stack (MVP)

Java 25.0.4.1 (Mandrel) + Quarkus 4 · PostgreSQL 17+ (RLS) · Flyway · React 19 + TypeScript (web) ·
Keycloak auto-hospedado — MVP em Docker Compose. K8s + ArgoCD + Helm = alvo SaaS.
**Fora do MVP** (evolução): Kestra, mensageria dedicada, mobile, IA.

## Regras

- "Promover o genérico, manter o específico" — ver [platform-standards/standards/](https://github.com/fbso-techsolutions/platform-standards).
- Visão e escopo: [docs/README.md](docs/README.md) · projeto: [PRJ-CORP-2026-0000-CRM](projects/PRJ-CORP-2026-0000-CRM).
