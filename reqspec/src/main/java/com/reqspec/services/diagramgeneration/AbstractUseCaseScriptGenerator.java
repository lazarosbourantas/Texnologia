package com.reqspec.services.diagramgeneration;

import com.reqspec.domain.Project;

/**
 * Template Method base class for use case script generation.
 * Defines the fixed algorithmic skeleton: header → actors → use cases
 * → relationships → footer. Subclasses override each step to produce
 * tool-specific syntax.
 */
public abstract class AbstractUseCaseScriptGenerator
        implements UseCaseScriptGenerationStrategy {

    /**
     * Final template method — defines the generation order and cannot be overridden.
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
     * Appends the tool-specific header (e.g., @startuml declaration, title).
     */
    protected abstract void appendHeader(StringBuilder script, Project project);

    /**
     * Appends actor declarations.
     */
    protected abstract void appendActors(StringBuilder script, Project project);

    /**
     * Appends use case declarations.
     */
    protected abstract void appendUseCases(StringBuilder script, Project project);

    /**
     * Appends actor-to-use-case relationships.
     */
    protected abstract void appendRelationships(StringBuilder script, Project project);

    /**
     * Appends the tool-specific footer (e.g., @enduml).
     */
    protected abstract void appendFooter(StringBuilder script);
}
