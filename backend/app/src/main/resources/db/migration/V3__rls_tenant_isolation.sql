-- RLS (Row-Level Security) — segunda camada de isolamento (ADR-002 · BR-0005 · guardrail multi-tenant).
--
-- Fail-closed: sem `app.current_tenant` definido, `current_setting('app.current_tenant', true)`
-- devolve NULL → `tenant_id = NULL` é NULL (não TRUE) → a linha é filtrada (0 linhas) e
-- INSERT/UPDATE é rejeitado. A app define o valor via `SET LOCAL app.current_tenant = '<uuid>'`
-- na conexão transacional (transaction-scoped, não vaza entre transações).

-- ── Papel de aplicação (não-superuser) ─────────────────────────────────────────
-- O superuser `sociera` (POSTGRES_USER do docker-compose) contornaria a RLS. A app roda com
-- `sociera_app` (não-superuser), sujeito à política; o `sociera` fica só para o Flyway.
DO $$
BEGIN
  IF NOT EXISTS (SELECT FROM pg_roles WHERE rolname = 'sociera_app') THEN
    CREATE ROLE sociera_app LOGIN PASSWORD 'sociera';
  END IF;
END $$;

GRANT USAGE ON SCHEMA common TO sociera_app;
GRANT SELECT, INSERT, UPDATE, DELETE ON common.outbox_events TO sociera_app;

-- ── Outbox compartilhado (única tabela multitenant até aqui) ───────────────────
ALTER TABLE common.outbox_events ENABLE ROW LEVEL SECURITY;

-- FORCE: aplica RLS até para o owner da tabela. (Superuser ainda contorna — por isso a app
-- usa `sociera_app`, não o `sociera`.)
ALTER TABLE common.outbox_events FORCE ROW LEVEL SECURITY;

DROP POLICY IF EXISTS tenant_isolation ON common.outbox_events;
CREATE POLICY tenant_isolation ON common.outbox_events
    USING (tenant_id = current_setting('app.current_tenant', true)::uuid)
    WITH CHECK (tenant_id = current_setting('app.current_tenant', true)::uuid);
