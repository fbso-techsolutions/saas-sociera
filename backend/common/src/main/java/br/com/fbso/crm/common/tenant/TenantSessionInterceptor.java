package br.com.fbso.crm.common.tenant;

import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
import jakarta.transaction.Status;
import jakarta.transaction.TransactionManager;

/**
 * Aplica {@code SET LOCAL app.current_tenant} no início de um método {@link TenantAware}.
 *
 * <p>Prioridade {@code 300} (maior que o interceptor {@code @Transactional}, 200) garante que
 * roda <strong>dentro</strong> da transação: o {@code SET LOCAL} vale para a conexão usada pelo
 * método e é descartado no commit/rollback.
 */
@TenantAware
@Interceptor
@Priority(Interceptor.Priority.PLATFORM_BEFORE + 300)
public class TenantSessionInterceptor {

    @Inject
    TenantSessionEnabler enabler;

    @Inject
    TransactionManager transactionManager;

    @AroundInvoke
    public Object applyTenantContext(InvocationContext context) throws Exception {
        enabler.enable();
        if (transactionManager.getStatus() != Status.STATUS_ACTIVE) {
            throw new IllegalStateException(
                "@TenantAware exige uma transação ativa — use também @Transactional");
        }
        return context.proceed();
    }
}
