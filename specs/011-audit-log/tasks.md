# Implementation Tasks: Audit Log (011-audit-log)

> Reference: [spec.md](./spec.md)
> These tasks describe the planned implementation work. Nothing in this feature has been implemented yet.

1. ~~**Define the `AuditLogEntry` JPA entity and schema**~~ — **Done**
   Create the `AuditLogEntry` entity (id, entityType, entityId, action, actor, timestamp, previousState, newState) and the corresponding database table, per the data model in the spec.

2. ~~**Create `AuditLogRepository`**~~ — **Done**
   Add a Spring Data JPA repository for `AuditLogEntry` supporting filtered, paginated queries by entity type, entity id, actor, action, and timestamp range.

3. ~~**Define the `AuditAction` enum and actor resolution strategy**~~ — **Done**
   Add the `CREATE` / `UPDATE` / `DELETE` action enum, and implement a mechanism to resolve the current actor (authenticated user or a defined system actor identifier) for use when writing audit entries.

4. ~~**Implement `AuditLogService` for writing audit entries**~~ — **Done**
   Build a service responsible for constructing and persisting `AuditLogEntry` records, including serialization of previous/new entity state, and resilient (best-effort) write behavior that does not fail the originating business transaction.

5. **Hook audit capture into entity lifecycle events**
   Wire up the capture mechanism (e.g., JPA entity listeners / `@EntityListeners`, or AOP around service methods) so that create, update, and delete operations on tracked entities automatically trigger an audit log write.

6. **Implement the audit log query REST API**
   Add a read-only controller/endpoint (e.g., `GET /api/audit-logs`) supporting filtering by entity type, entity id, actor, action, and date range, with pagination.

7. **Add DTOs and mapping for audit log responses**
   Create request/response DTOs for the query API and mapping logic between `AuditLogEntry` and the response DTO, avoiding leaking internal persistence details.

8. **Add validation and error handling for the audit query API**
   Implement input validation for query parameters (e.g., invalid date ranges, unknown action types) and consistent error responses via the existing exception handling structure.

9. **Add automated tests for audit log capture and querying**
   Write unit/integration tests covering: audit entry creation on CRUD operations, immutability of entries, correct filtering/pagination behavior, and persistence of audit entries after source entity deletion.
