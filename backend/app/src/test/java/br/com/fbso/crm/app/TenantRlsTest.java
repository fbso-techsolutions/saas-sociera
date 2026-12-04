package br.com.fbso.crm.app;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.UUID;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import io.agroal.api.AgroalDataSource;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;

/**
 * Prova o critério da TASK-0008 (camada de banco): a RLS nega query sem {@code app.current_tenant}
 * (fail-closed, BR-0005) e isola tenants. O datasource de teste é o {@code sociera_migrator}
 * (BYPASSRLS) apenas para seed/limpeza; as asserções trocam para {@code sociera_app} na mesma
 * conexão ({@code SET LOCAL ROLE}), provando o papel de runtime de menor privilégio (ADR-007).
 */
@QuarkusTest
public class TenantRlsTest {

    private static final UUID TENANT_A = UUID.fromString("11111111-1111-1111-1111-111111111111");
    private static final UUID TENANT_B = UUID.fromString("22222222-2222-2222-2222-222222222222");

    @Inject
    AgroalDataSource dataSource;

    @Test
    public void rlsFailsClosedAndIsolatesTenants() throws SQLException {
        seed(TENANT_A);
        seed(TENANT_B);

        try (Connection conn = dataSource.getConnection()) {
            // Cenário 0: o papel de runtime não é superuser nem bypassa a RLS.
            conn.setAutoCommit(false);
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("SET LOCAL ROLE sociera_app");
                assertRuntimeRole(stmt);
            } finally {
                conn.rollback();
            }

            // Cenário 2 (fail-closed): como sociera_app, sem app.current_tenant → 0 linhas.
            conn.setAutoCommit(false);
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("SET LOCAL ROLE sociera_app");
                try (ResultSet rs = stmt.executeQuery(
                     "SELECT count(*) FROM common.outbox_events WHERE event_type = 'rls-test'")) {
                    rs.next();
                    Assertions.assertEquals(0L, rs.getLong(1),
                        "sem app.current_tenant a query deveria devolver 0 linhas (fail-closed)");
                }
            } finally {
                conn.rollback();
            }

            // Cenário 1 (isolamento): como sociera_app, SET LOCAL tenant A → só linhas de A.
            conn.setAutoCommit(false);
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("SET LOCAL ROLE sociera_app");
                stmt.execute("SET LOCAL app.current_tenant = '" + TENANT_A + "'");
                try (ResultSet rs = stmt.executeQuery(
                     "SELECT tenant_id FROM common.outbox_events WHERE event_type = 'rls-test'")) {
                    int rows = 0;
                    while (rs.next()) {
                        Assertions.assertEquals(TENANT_A, rs.getObject("tenant_id", UUID.class),
                            "tenant A não pode enxergar dados de B");
                        rows++;
                    }
                    Assertions.assertTrue(rows > 0, "deveria haver ao menos uma linha do tenant A");
                }
            } finally {
                conn.rollback();
            }

            // Cenário 3: INSERT sem app.current_tenant é rejeitado pelo WITH CHECK da policy.
            conn.setAutoCommit(false);
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("SET LOCAL ROLE sociera_app");
                Assertions.assertThrows(SQLException.class, () -> stmt.executeUpdate(
                    "INSERT INTO common.outbox_events"
                        + " (id, tenant_id, event_type, aggregate_id, payload, created_at)"
                        + " VALUES ('" + UUID.randomUUID() + "', '" + TENANT_A + "', 'rls-test', '"
                        + UUID.randomUUID() + "', '{}', NOW())"),
                    "INSERT sem app.current_tenant deveria violar a policy RLS");
            } finally {
                conn.rollback();
            }
        } finally {
            cleanup();
        }
    }

    /** Confirma que o papel de runtime é exatamente `sociera_app`, sem poderes de bypass. */
    private void assertRuntimeRole(Statement stmt) throws SQLException {
        try (ResultSet rs = stmt.executeQuery(
             "SELECT current_user, usesuper, usebypassrls FROM pg_user WHERE usename = current_user")) {
            Assertions.assertTrue(rs.next(), "pg_user deveria retornar o papel atual");
            Assertions.assertEquals("sociera_app", rs.getString("current_user"));
            Assertions.assertFalse(rs.getBoolean("usesuper"), "sociera_app não pode ser superuser");
            Assertions.assertFalse(rs.getBoolean("usebypassrls"), "sociera_app não pode bypassar RLS");
        }
    }

    /** Seed como migrator (BYPASSRLS) — contorna a RLS só para montar o cenário. */
    private void seed(UUID tenantId) throws SQLException {
        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("INSERT INTO common.outbox_events"
                + " (id, tenant_id, event_type, aggregate_id, payload, created_at)"
                + " VALUES ('" + UUID.randomUUID() + "', '" + tenantId + "', 'rls-test', '"
                + UUID.randomUUID() + "', '{}', NOW())");
        }
    }

    private void cleanup() throws SQLException {
        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("DELETE FROM common.outbox_events WHERE event_type = 'rls-test'");
        }
    }
}
