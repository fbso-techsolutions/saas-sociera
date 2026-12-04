package br.com.fbso.crm.app;

import java.util.UUID;

import br.com.fbso.crm.common.tenant.TenantContext;
import jakarta.annotation.Priority;
import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.inject.Alternative;

/**
 * Substitui o {@link TenantContext} nos testes que não passam por uma requisição HTTP com JWT.
 * Fornece um tenant fixo para exercitar o wiring de RLS ({@code @TenantAware}).
 */
@Alternative
@Priority(1)
@RequestScoped
public class FixedTenantContext extends TenantContext {

    public static final UUID TENANT_ID = UUID.fromString("11111111-1111-1111-1111-111111111111");

    @Override
    public UUID tenantId() {
        return TENANT_ID;
    }
}
