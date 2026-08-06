package com.coditas.auditlogdemo.repository;

import com.coditas.auditlogdemo.model.AuditLogEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

/**
 * JpaSpecificationExecutor lets callers (the future query API) combine any subset of
 * entityType / entityId / actor / action / timestamp-range filters without a combinatorial
 * explosion of derived query methods.
 */
public interface AuditLogRepository extends JpaRepository<AuditLogEntry, Long>,
        JpaSpecificationExecutor<AuditLogEntry> {
}
