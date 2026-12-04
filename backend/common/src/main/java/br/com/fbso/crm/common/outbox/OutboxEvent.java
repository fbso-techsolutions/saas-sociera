package br.com.fbso.crm.common.outbox;

import java.time.Instant;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import org.hibernate.annotations.Filter;
import org.hibernate.annotations.FilterDef;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.ParamDef;
import org.hibernate.type.SqlTypes;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;

/**
 * Outbox compartilhado (ADR-004) — evento de domínio gravado na mesma transação, sem broker.
 *
 * <p>Multitenant (ADR-002, camada de aplicação): {@link Filter} por {@code tenant_id}, com o
 * {@link FilterDef} {@code tenantFilter} registrado no {@code SessionFactory}. Toda query de
 * {@code OutboxEvent} passa pelo filtro; a camada de banco (RLS) é a defesa adicional (TASK-0008).
 */
@Entity
@Table(name = "outbox_events", schema = "common")
@FilterDef(name = "tenantFilter", parameters = @ParamDef(name = "tenantId", type = UUID.class))
@Filter(name = "tenantFilter", condition = "tenant_id = :tenantId")
public class OutboxEvent extends PanacheEntityBase {

    @Id
    public UUID id;

    @Column(name = "tenant_id", nullable = false)
    public UUID tenantId;

    @Column(name = "event_type", nullable = false, length = 100)
    public String eventType;

    @Column(name = "aggregate_id", nullable = false)
    public UUID aggregateId;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(nullable = false)
    public String payload;

    @Column(name = "published_at")
    public Instant publishedAt;

    @Column(name = "created_at", nullable = false)
    public Instant createdAt;
}
