-- RLS (Row-Level Security) — segunda camada de isolamento (ADR-002 · BR-0005 · guardrail multi-tenant).
--
-- Fail-closed: sem `app.current_tenant` definido, `current_setting('app.current_tenant', true)`
-- devolve NULL → `tenant_id = NULL` é NULL (não TRUE) → a linha é filtrada (0 linhas) e
-- INSERT/UPDATE é rejeitado. A app define o valor via `SET LOCAL app.current_tenant = '<uuid>'`
-- na conexão transacional (transaction-scoped, não vaza entre transações).

-- ── Papéis e grants ─────────────────────────────────────────────────────────────
-- Papéis (`sociera_app` runtime · `sociera_migrator` Flyway CLI) são provisionados por
-- IaC/init (ADR-007) — nunca por migration, e sem senha no repositório. Os grants do runtime
-- (incluindo default privileges para tabelas/sequences futuras) ficam em V4.

-- ── Outbox compartilhado (única tabela multitenant até aqui) ───────────────────
ALTER TABLE common.outbox_events ENABLE ROW LEVEL SECURITY;

-- FORCE: aplica RLS até para o owner da tabela. (Superuser ainda contorna — por isso a app
-- usa `sociera_app`, não o `sociera`.)
ALTER TABLE common.outbox_events FORCE ROW LEVEL SECURITY;

DROP POLICY IF EXISTS tenant_isolation ON common.outbox_events;
CREATE POLICY tenant_isolation ON common.outbox_events
    USING (tenant_id = current_setting('app.current_tenant', true)::uuid)
    WITH CHECK (tenant_id = current_setting('app.current_tenant', true)::uuid);
