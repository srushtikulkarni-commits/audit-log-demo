# Feature Specification: Audit Log

- **Feature ID:** 011-audit-log
- **Status:** Draft
- **Author:** Srushti Kulkarni

## Summary

Introduce an audit logging capability to the application that records who did what, to which resource, and when — for the purpose of traceability, compliance, and troubleshooting. This document specifies the behavior and data model for the audit log system. It does not include implementation.

## Motivation

As the application grows to support create/update/delete operations on business entities, there is currently no record of who changed what data or when. This makes it difficult to:

- Investigate unexpected data changes.
- Support compliance requirements around change traceability.
- Provide accountability for user/system actions.

## Goals

- Automatically capture an audit record whenever a tracked entity is created, updated, or deleted.
- Persist audit records independently of the entities they describe, so audit history survives deletion of the original record.
- Expose a read-only API to query audit log entries (by entity type, entity id, actor, action, and date range).
- Store enough detail in each entry to answer "who changed what, when, and how."

## Non-Goals

- Real-time alerting or notifications based on audit events.
- Audit log UI/dashboard (API only for this phase).
- Archival/retention policies and automated purging of old audit records.
- Auditing of read-only (GET) operations.
- Field-level diffing/comparison UI (raw before/after values are stored, but rendering a diff is out of scope).

## Actors

- **System User** — an authenticated user performing an action that should be audited.
- **System/Service** — automated processes that also perform auditable actions (e.g., scheduled jobs).
- **Auditor/Admin** — a user who queries the audit log via the read API.

## Functional Requirements

1. **Capture on data change**
   - The system must create an audit log entry whenever a tracked entity is created, updated, or deleted.
   - Each entry must record: entity type, entity ID, action type (CREATE, UPDATE, DELETE), actor (user or system identifier), timestamp, and the changed data (previous and new state, where applicable).

2. **Immutability**
   - Audit log entries must be write-once. There is no update or delete operation exposed for audit entries themselves.

3. **Query API**
   - Provide an endpoint to list/search audit log entries, filterable by:
     - Entity type
     - Entity ID
     - Actor
     - Action type
     - Date/time range
   - Results must be paginated.

4. **Association with source entity**
   - Each audit entry must reference the entity type and entity ID it relates to, but must not have a hard foreign-key dependency that would block deletion of the source entity.

5. **Actor attribution**
   - Every audit entry must record which user or system process performed the action. If no authenticated actor is available (e.g., anonymous or system-initiated), the entry must record a well-defined system actor identifier instead of being left blank.

## Non-Functional Requirements

- Audit log writes must not cause the primary business operation to fail if the audit write itself fails (auditing should be resilient/best-effort, not a hard dependency of the core transaction) — the exact durability guarantee will be decided during design.
- Audit log storage should be designed to scale independently of business tables (e.g., separate table growth pattern).
- Query endpoint responses should be paginated to avoid large payloads.

## Data Model (Conceptual)

**AuditLogEntry**
| Field | Description |
|---|---|
| id | Unique identifier of the audit entry |
| entityType | Type/class name of the audited entity (e.g., "Order") |
| entityId | Identifier of the audited entity |
| action | CREATE / UPDATE / DELETE |
| actor | Identifier of the user or system that performed the action |
| timestamp | When the action occurred |
| previousState | Serialized representation of the entity before the change (nullable for CREATE) |
| newState | Serialized representation of the entity after the change (nullable for DELETE) |

## Open Questions

- Should audit entries be stored in the same database as business data, or a separate audit-specific store?
- What format should `previousState`/`newState` use (JSON string, structured columns, etc.)?
- Should there be a maximum retention period, even though purge/archival is out of scope for this phase?
- Which entities in the system are "tracked" for auditing — all, or an explicit opt-in list?

## Acceptance Criteria

- Creating, updating, or deleting a tracked entity results in exactly one corresponding audit log entry.
- Audit log entries cannot be modified or deleted through any exposed API.
- The audit query API returns correctly filtered, paginated results for entity type, entity ID, actor, action, and date range filters.
- Audit entries persist even after the referenced entity is deleted.
