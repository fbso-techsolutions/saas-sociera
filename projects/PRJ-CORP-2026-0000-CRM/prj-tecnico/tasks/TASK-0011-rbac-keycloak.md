# ⚙️ TASK-0011 — RBAC: papéis e permissões no Keycloak

| Campo | Valor |
|---|---|
| **Origem** | [US-FEAT-0002.0003-0005](../../prj-produto/user-stories/US-FEAT-0002.0003-0005-rbac-recursos.md) |
| **Projeto** | Sociera by FBSO · PRJ-CORP-2026-0000-CRM |
| **Sprint** | [Sprint 2](../../prj-produto/sprints/sprint-0002-rbac-parties-leads.md) |
| **Dono** | Romeu Augusto (Tech Lead) · apoio Thiago Daniel |
| **Esforço** | 6h |
| **Depende de** | [TASK-0004](TASK-0004-realm-client-keycloak.md) · [TASK-0005](TASK-0005-login-oidc.md) |

## 1. Objetivo

Modelar os papéis e permissões do tenant no Keycloak e emitir as claims de autorização no token,
sem hardcode por usuário.

## 2. O que implementar/entregar

- Matriz papéis × recursos (ex.: `tenant_admin`, `sales`, `viewer` × `party:*`, `lead:*`).
- Roles/client roles no `realm-export.json` + mappers para o token.
- Documentação da matriz (fonte única) e exemplo de token decodificado.
- Teste de emissão: token contém os papéis/permissões esperados.

## 3. Critério de saída

- [ ] Token emitido pelo realm contém os papéis/permissões do usuário.
- [ ] Matriz papéis × recursos versionada e revisada — [matriz RBAC](../../../../docs/tecnico/seguranca/rbac-matriz.md).
- [ ] Nenhum papel/permissão hardcoded no código.

## 4. Execução (log)

| Data | Ação/Comando | Resultado esperado | Resultado obtido |
|---|---|---|---|
| — | — | — | — (a preencher) |

**Decisões/desvios:** — (a preencher)

## 5. Runbook

### 5.1 Validar

```bash
# subir Keycloak e obter token de um usuário de teste
docker compose -f infra/docker-compose.yml up -d --wait keycloak
# decodificar o payload e conferir os papéis
```

### 5.2 Parar/resetar

```bash
docker compose -f infra/docker-compose.yml down       # preserva volume
docker compose -f infra/docker-compose.yml down -v    # reset (reimporta o realm)
```
