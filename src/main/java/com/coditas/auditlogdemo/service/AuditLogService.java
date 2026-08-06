package com.coditas.auditlogdemo.service;

import com.coditas.auditlogdemo.model.AuditAction;
import com.coditas.auditlogdemo.model.AuditLogEntry;
import com.coditas.auditlogdemo.repository.AuditLogRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

/**
 * Writes audit entries on a best-effort basis: any failure (serialization, persistence)
 * is caught and logged here rather than propagated, so auditing can never fail the
 * originating business operation. Runs in its own new transaction so it commits/fails
 * independently of whatever transaction the caller is in.
 */
@Service
public class AuditLogService {

    private static final Logger log = LoggerFactory.getLogger(AuditLogService.class);

    private final AuditLogRepository auditLogRepository;
    private final ActorResolver actorResolver;
    private final ObjectMapper objectMapper;

    public AuditLogService(AuditLogRepository auditLogRepository, ActorResolver actorResolver,
                            ObjectMapper objectMapper) {
        this.auditLogRepository = auditLogRepository;
        this.actorResolver = actorResolver;
        this.objectMapper = objectMapper;
    }

    public void recordCreate(String entityType, Object entityId, Object newState) {
        record(entityType, entityId, AuditAction.CREATE, null, newState);
    }

    public void recordUpdate(String entityType, Object entityId, Object previousState, Object newState) {
        record(entityType, entityId, AuditAction.UPDATE, previousState, newState);
    }

    public void recordDelete(String entityType, Object entityId, Object previousState) {
        record(entityType, entityId, AuditAction.DELETE, previousState, null);
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void record(String entityType, Object entityId, AuditAction action, Object previousState, Object newState) {
        try {
            AuditLogEntry entry = new AuditLogEntry(
                    entityType,
                    String.valueOf(entityId),
                    action,
                    actorResolver.resolveActor(),
                    Instant.now(),
                    serialize(previousState),
                    serialize(newState)
            );
            auditLogRepository.save(entry);
        } catch (Exception e) {
            log.error("Failed to write audit log entry for {} {} ({}): {}",
                    entityType, entityId, action, e.getMessage(), e);
        }
    }

    private String serialize(Object state) {
        if (state == null) {
            return null;
        }
        if (state instanceof String s) {
            return s;
        }
        try {
            return objectMapper.writeValueAsString(state);
        } catch (Exception e) {
            log.warn("Failed to serialize audit state, falling back to toString(): {}", e.getMessage());
            return String.valueOf(state);
        }
    }
}
