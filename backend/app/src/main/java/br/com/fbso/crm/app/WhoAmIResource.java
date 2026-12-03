package br.com.fbso.crm.app;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.jwt.JsonWebToken;

/**
 * Endpoint de prova do OIDC — retorna o `sub` e o `tenant_id` (claim UUID) do token validado.
 */
@Path("/api/me")
public class WhoAmIResource {

    @Inject
    JsonWebToken jwt;

    public record Me(String sub, String tenantId) {
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Me me() {
        Object sub = jwt.getClaim("sub");
        Object tenant = jwt.getClaim("tenant_id");
        return new Me(sub != null ? sub.toString() : null, tenant != null ? tenant.toString() : null);
    }
}
