package br.com.fbso.crm.app;

import java.sql.SQLException;
import java.sql.Statement;
import java.time.Instant;
import java.util.UUID;

import org.hibernate.Session;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import br.com.fbso.crm.common.outbox.OutboxEvent;
import br.com.fbso.crm.common.outbox.OutboxWriter;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

/**
 * Prova que {@code @TenantAware} aplica {@code SET LOCAL app.current_tenant} na transação e que
 * a escrita passa pela RLS como {@code sociera_app} (ADR-007).
 *
 * <p>O datasource de teste é o migrator (BYPASSRLS) para montar o cenário; a conexão é trocada
 * para o papel de runtime antes da escrita, como acontece em produção.
 */
@QuarkusTest
public class TenantSessionEnablerTest {

    private static final String EVENT_TYPE = "tenant-session-test";

    @Inject
    OutboxWriter outboxWriter;

    @Inject
    EntityManager em;

    @Test
    @Transactional
    public void tenantAwareWriteSetsRlsContext() throws SQLException {
        // Força o papel de runtime na conexão da transação de teste.
        em.unwrap(Session.class).doWork(conn -> {
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("SET LOCAL ROLE sociera_app");
            }
        });

        OutboxEvent event = new OutboxEvent();
        event.id = UUID.randomUUID();
        event.tenantId = FixedTenantContext.TENANT_ID;
        event.eventType = EVENT_TYPE;
        event.aggregateId = UUID.randomUUID();
        event.payload = "{}";
        event.createdAt = Instant.now();

        // O interceptor @TenantAware define app.current_tenant antes do INSERT.
        outboxWriter.append(event);

        Long count = em.createQuery(
                "select count(e) from OutboxEvent e where e.eventType = :eventType", Long.class)
            .setParameter("eventType", EVENT_TYPE)
            .getSingleResult();
        Assertions.assertEquals(1L, count,
            "o evento deveria estar visível para o tenant definido em app.current_tenant");

        // Limpeza dentro da transação (a RLS permite ao tenant apagar o próprio dado).
        em.createStatement("delete from OutboxEvent e where e.eventType = :eventType")
            .setParameter("eventType", EVENT_TYPE)
            .execute();
    }
}
