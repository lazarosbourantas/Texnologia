package com.reqspec.services.diagramgeneration;

import com.reqspec.domain.Project;

/**
 * Strategy interface for use case diagram script generation.
 * Each concrete implementation produces a script for a specific
 * text-based UML tool (e.g., PlantUML, Nomnoml).
 */
public interface UseCaseScriptGenerationStrategy {

    /**
     * Generates a diagram script from the given project's use cases and actors.
     *
     * @param project the project containing use cases and actors
     * @return the diagram script as a string
     */
    String generateScript(Project project);
}
