package com.reqspec.services.diagramgeneration;

import com.reqspec.domain.Project;

/**
 * Bash Template Method class gia use case script generation.
 * Orizei to stathero skeleton: header, actors, use cases,
 * relationships kai footer. Oi subclasses kanoun override kathe vhma
 * gia na paragei h kathe mia to tool-specific syntax.
 */
public abstract class AbstractUseCaseScriptGenerator
        implements UseCaseScriptGenerationStrategy {

    /**
     * Final template method: orizei th seira generation kai den ginetai override.
     */
    @Override
    public final String generateScript(Project project) {
        StringBuilder script = new StringBuilder();
        appendHeader(script, project);
        appendActors(script, project);
        appendUseCases(script, project);
        appendRelationships(script, project);
        appendFooter(script);
        return script.toString();
    }

    /**
     * Prosthetei to tool-specific header, px @startuml declaration kai title.
     */
    protected abstract void appendHeader(StringBuilder script, Project project);

    /**
     * Prosthetei ta actor declarations.
     */
    protected abstract void appendActors(StringBuilder script, Project project);

    /**
     * Prosthetei ta use case declarations.
     */
    protected abstract void appendUseCases(StringBuilder script, Project project);

    /**
     * Prosthetei tis actor-to-use-case relationships.
     */
    protected abstract void appendRelationships(StringBuilder script, Project project);

    /**
     * Prosthetei to tool-specific footer, px @enduml.
     */
    protected abstract void appendFooter(StringBuilder script);
}
