package com.coditas.auditlogdemo.service;

/**
 * Resolves the identifier of whoever is performing the current operation, for
 * attribution on audit log entries. Never returns null/blank - callers with no
 * authenticated actor fall back to a well-defined system identifier.
 */
public interface ActorResolver {

    String resolveActor();
}
