package com.reqspec.services.diagramgeneration;

import com.reqspec.domain.Project;

/**
 * Bash Template Method class gia class diagram script generation.
 * Orizei to stathero skeleton: header, class declarations,
 * relationships kai footer. Oi subclasses kanoun override kathe vhma.
 */
public abstract class AbstractClassDiagramScriptGenerator
        implements ClassDiagramScriptGenerationStrategy {

    /**
     * Final template method: orizei th seira generation kai den ginetai override.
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
     * Prosthetei to tool-specific header, px @startuml declaration kai title.
     */
    protected abstract void appendHeader(StringBuilder script, Project project);

    /**
     * Prosthetei ta class declarations mazi me responsibilities.
     */
    protected abstract void appendClasses(StringBuilder script, Project project);

    /**
     * Prosthetei tis collaboration relationships metaksu classes.
     */
    protected abstract void appendRelationships(StringBuilder script, Project project);

    /**
     * Prosthetei to tool-specific footer.
     */
    protected abstract void appendFooter(StringBuilder script);
}
