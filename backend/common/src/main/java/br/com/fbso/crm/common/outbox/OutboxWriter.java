package br.com.fbso.crm.common.outbox;

import br.com.fbso.crm.common.tenant.TenantAware;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

/**
 * Grava um evento na Outbox dentro da transação do caso de uso (ADR-004).
 *
 * <p>{@link TenantAware} define {@code app.current_tenant} antes do {@code INSERT}, então a
 * política RLS valida o {@code tenant_id} do evento (ADR-002/ADR-007). Toda escrita
 * multitenant deve passar por um bean anotado assim — nunca pelo datasource privilegiado.
 */
@ApplicationScoped
@Transactional
@TenantAware
public class OutboxWriter {

    public void append(OutboxEvent event) {
        event.persist();
    }
}
