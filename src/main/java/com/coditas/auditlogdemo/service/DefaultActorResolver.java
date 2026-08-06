package com.coditas.auditlogdemo.service;

import org.springframework.stereotype.Component;

/**
 * Default ActorResolver. The application has no authentication mechanism yet, so this
 * resolves to a request/thread-scoped actor set via {@link #setCurrentActor(String)}
 * (e.g. by a future auth filter), falling back to {@link #SYSTEM_ACTOR} otherwise.
 */
@Component
public class DefaultActorResolver implements ActorResolver {

    public static final String SYSTEM_ACTOR = "SYSTEM";

    private static final ThreadLocal<String> CURRENT_ACTOR = new ThreadLocal<>();

    public static void setCurrentActor(String actor) {
        CURRENT_ACTOR.set(actor);
    }

    public static void clearCurrentActor() {
        CURRENT_ACTOR.remove();
    }

    @Override
    public String resolveActor() {
        String actor = CURRENT_ACTOR.get();
        return (actor != null && !actor.isBlank()) ? actor : SYSTEM_ACTOR;
    }
}
