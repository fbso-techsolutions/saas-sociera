package br.com.fbso.crm.app;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import org.hibernate.Session;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import br.com.fbso.crm.common.outbox.OutboxEvent;
import io.quarkus.hibernate.orm.panache.Panache;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.transaction.Transactional;

/**
 * Prova o critério da TASK-0007: consulta de entidade multitenant retorna só dados do tenant
 * do contexto (filtro {@code tenantFilter} por {@code tenant_id}).
 */
@QuarkusTest
public class TenantFilterTest {

    private static final UUID TENANT_A = UUID.fromString("11111111-1111-1111-1111-111111111111");
    private static final UUID TENANT_B = UUID.fromString("22222222-2222-2222-2222-222222222222");

    @Test
    @Transactional
    public void crossTenantQueryReturnsOnlyCurrentTenant() {
        insertEvent(TENANT_A, "a");
        insertEvent(TENANT_B, "b");

        // Habilita o filtro para o tenant A — o mesmo que o TenantFilterRequestFilter faz por request.
        Session session = Panache.getEntityManager().unwrap(Session.class);
        session.enableFilter("tenantFilter").setParameter("tenantId", TENANT_A);

        List<OutboxEvent> events = OutboxEvent.listAll();
        Assertions.assertFalse(events.isEmpty(), "deveria haver eventos do tenant A");
        Assertions.assertTrue(
            events.stream().allMatch(e -> e.tenantId.equals(TENANT_A)),
            "vazamento cross-tenant: " + events
        );

        OutboxEvent.deleteAll();
    }

    private void insertEvent(UUID tenantId, String suffix) {
        OutboxEvent e = new OutboxEvent();
        e.id = UUID.randomUUID();
        e.tenantId = tenantId;
        e.eventType = "test";
        e.aggregateId = UUID.randomUUID();
        e.payload = "{\"x\":\"" + suffix + "\"}";
        e.createdAt = Instant.now();
        e.persist();
    }
}
