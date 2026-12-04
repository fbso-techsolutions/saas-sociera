package br.com.fbso.crm.common.tenant;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.interceptor.InterceptorBinding;

/**
 * Marca um bean/método transacional que precisa de {@code app.current_tenant} definido na
 * conexão antes de acessar dados multitenant.
 *
 * <p>Use <strong>junto</strong> com {@link jakarta.transaction.Transactional}: o interceptor
 * {@link TenantSessionInterceptor} roda dentro da transação e aplica o {@code SET LOCAL} da
 * {@link TenantSessionEnabler}. Sem transação ativa ele falha explicitamente (evita um
 * {@code SET LOCAL} que se perderia no commit).
 */
@InterceptorBinding
@Target({ ElementType.TYPE, ElementType.METHOD })
@Retention(RetentionPolicy.RUNTIME)
public @interface TenantAware {
}
