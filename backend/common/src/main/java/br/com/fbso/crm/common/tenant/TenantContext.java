package br.com.fbso.crm.common.tenant;

import java.util.UUID;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.ForbiddenException;

import org.eclipse.microprofile.jwt.JsonWebToken;

/**
 * Contexto de tenant da requisição — deriva o {@code tenant_id} do token JWT autenticado.
 *
 * <p>BR-0004: o {@code tenant_id} nunca vem de parâmetro do cliente, sempre do contexto
 * autenticado. Base do filtro automático do Hibernate (ADR-002, camada de aplicação).
 * A resolução é <em>lazy</em>: só falha (403) quando {@link #tenantId()} é de fato usado,
 * para não quebrar rotas sem tenant (ex.: healthcheck).
 */
@RequestScoped
public class TenantContext {

    @Inject
    JsonWebToken jwt;

    private UUID tenantId;

    /** UUID do tenant do usuário autenticado; 403 se o token não carregar {@code tenant_id}. */
    public UUID tenantId() {
        if (tenantId == null) {
            Object claim = jwt.getClaim("tenant_id");
            if (claim == null || claim.toString().isBlank()) {
                throw new ForbiddenException("Token sem tenant_id");
            }
            try {
                tenantId = UUID.fromString(claim.toString());
            } catch (IllegalArgumentException e) {
                throw new ForbiddenException("tenant_id inválido");
            }
        }
        return tenantId;
    }
}
