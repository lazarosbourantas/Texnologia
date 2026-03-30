package com.reqspec.services.diagramgeneration;

import com.reqspec.domain.Project;

/**
 * Template Method base class for class diagram script generation.
 * Defines the fixed algorithmic skeleton: header → class declarations
 * → relationships → footer. Subclasses override each step.
 */
public abstract class AbstractClassDiagramScriptGenerator
        implements ClassDiagramScriptGenerationStrategy {

    /**
     * Final template method — defines the generation order and cannot be overridden.
     */
    @Override
    public final String generateScript(Project project) {
        StringBuilder script = new StringBuilder();
        appendHeader(script, project);
        appendClasses(script, project);
        appendRelationships(script, project);
        appendFooter(script);
        return script.toString();
    }

    /**
     * Appends the tool-specific header (e.g., @startuml declaration, title).
     */
    protected abstract void appendHeader(StringBuilder script, Project project);

    /**
     * Appends class declarations with responsibilities.
     */
    protected abstract void appendClasses(StringBuilder script, Project project);

    /**
     * Appends collaboration relationships between classes.
     */
    protected abstract void appendRelationships(StringBuilder script, Project project);

    /**
     * Appends the tool-specific footer.
     */
    protected abstract void appendFooter(StringBuilder script);
}
