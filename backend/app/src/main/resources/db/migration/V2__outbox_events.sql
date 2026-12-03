-- Outbox compartilhado (ADR-004 — eventos na mesma transação, sem broker).
-- Vive no schema `common` (infraestrutura compartilhada), não no `automation`.
CREATE TABLE IF NOT EXISTS common.outbox_events (
    id            UUID PRIMARY KEY,
    tenant_id     UUID NOT NULL,
    event_type    VARCHAR(100) NOT NULL,
    aggregate_id  UUID NOT NULL,
    payload       JSONB NOT NULL,
    published_at  TIMESTAMPTZ,
    created_at    TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE INDEX IF NOT EXISTS idx_outbox_unpublished
    ON common.outbox_events (created_at)
    WHERE published_at IS NULL;
