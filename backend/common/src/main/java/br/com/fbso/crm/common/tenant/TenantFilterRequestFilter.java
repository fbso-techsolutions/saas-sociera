package br.com.fbso.crm.common.tenant;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.ext.Provider;

import org.hibernate.Session;

/**
 * Habilita o filtro de tenant ({@code tenantFilter}) na Session do Hibernate a cada requisição
 * JAX-RS autenticada. Assim toda query de entidade multitenant é escopada ao tenant do token
 * (ADR-002, camada de aplicação). Rotas não-JAX-RS (ex.: {@code /q/health}) não passam por aqui.
 */
@Provider
@ApplicationScoped
public class TenantFilterRequestFilter implements ContainerRequestFilter {

    @Inject
    EntityManager em;

    @Inject
    TenantContext tenantContext;

    @Override
    public void filter(ContainerRequestContext requestContext) {
        Session session = em.unwrap(Session.class);
        session.enableFilter("tenantFilter").setParameter("tenantId", tenantContext.tenantId());
    }
}
