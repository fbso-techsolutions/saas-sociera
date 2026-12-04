package br.com.fbso.crm.common.tenant;

import java.sql.Statement;
import java.util.UUID;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

import org.hibernate.Session;

/**
 * Define {@code app.current_tenant} (PostgreSQL) na conexão transacional via {@code SET LOCAL}.
 *
 * <p>Deve ser chamado <strong>dentro</strong> de uma transação ({@link Transactional} REQUIRED):
 * junta a transação existente e o {@code SET LOCAL} vale só para aquela transação. BR-0005:
 * sem {@code app.current_tenant}, a política RLS nega a query (fail-closed) — defesa em
 * profundidade da camada de banco (ADR-002).
 */
@RequestScoped
public class TenantSessionEnabler {

    @Inject
    EntityManager em;

    @Inject
    TenantContext tenantContext;

    @Transactional
    public void enable() {
        UUID tenantId = tenantContext.tenantId();
        Session session = em.unwrap(Session.class);
        session.doWork(connection -> {
            // tenantId é um UUID (UUID.toString(), formato canônico) — sem risco de injeção.
            try (Statement stmt = connection.createStatement()) {
                stmt.execute("SET LOCAL app.current_tenant = '" + tenantId + "'");
            }
        });
    }
}
