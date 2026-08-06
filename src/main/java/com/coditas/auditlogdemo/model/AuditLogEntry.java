package com.coditas.auditlogdemo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

import java.time.Instant;

/**
 * Write-once record of a create/update/delete performed against a tracked entity.
 * Deliberately holds no JPA relationship to the audited entity so that deleting
 * the source row can never be blocked by (or cascade into) audit history.
 */
@Entity
@Table(name = "audit_log_entry")
public class AuditLogEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, updatable = false, length = 255)
    private String entityType;

    @Column(nullable = false, updatable = false, length = 255)
    private String entityId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, updatable = false, length = 20)
    private AuditAction action;

    @Column(nullable = false, updatable = false, length = 255)
    private String actor;

    @Column(nullable = false, updatable = false)
    private Instant timestamp;

    @Lob
    @Column(updatable = false)
    private String previousState;

    @Lob
    @Column(updatable = false)
    private String newState;

    protected AuditLogEntry() {
        // required by JPA
    }

    public AuditLogEntry(String entityType, String entityId, AuditAction action, String actor,
                          Instant timestamp, String previousState, String newState) {
        this.entityType = entityType;
        this.entityId = entityId;
        this.action = action;
        this.actor = actor;
        this.timestamp = timestamp;
        this.previousState = previousState;
        this.newState = newState;
    }

    public Long getId() {
        return id;
    }

    public String getEntityType() {
        return entityType;
    }

    public String getEntityId() {
        return entityId;
    }

    public AuditAction getAction() {
        return action;
    }

    public String getActor() {
        return actor;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public String getPreviousState() {
        return previousState;
    }

    public String getNewState() {
        return newState;
    }
}
