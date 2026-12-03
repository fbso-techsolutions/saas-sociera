# 🖥️ Frontend — Sociera

> Decisão de arquitetura: [ADR-006](../docs/tecnico/arquitetura/adrs/adr-006-arquitetura-frontend.md).

| Pasta | App | Status |
|---|---|---|
| [web/](web) | SPA do CRM (vendas + atendimento + gestão, módulos lazy + RBAC) | ✅ |
| backoffice/ | Admin SaaS (tenants, acessos, billing) — app separado | 🕓 futuro |
| [mobile/](mobile) | React Native (evolução) | 🕓 reservado |

## Escopo (web)

A SPA `web/` concentra **todas as capacidades do CRM** (vendas, atendimento, gestão, tarefas,
pipeline) — separadas internamente por **módulos lazy + RBAC**, não por apps. O **backoffice SaaS**
(administração de tenants/acessos/billing) será um app separado quando o requisito surgir (ADR-006).

## Stack (web)

React 19 + TypeScript (strict) + Vite + Tailwind CSS v4. Padrão:
[coding-standards-react.md](https://github.com/fbso-techsolutions/platform-standards/blob/main/standards/engineering/coding-standards-react.md).

## Build / run (web)

```bash
cd web
nvm use                     # Node 24.22.1 (.nvmrc)
npm ci                      # ou npm install (1ª vez)
npm run dev                 # dev server
npm run typecheck && npm run lint && npm run test   # gate local
```
