package com.reqspec.services.diagramgeneration;

import com.reqspec.domain.Project;

/**
 * Strategy interface for class diagram script generation.
 * Each concrete implementation produces a script for a specific
 * text-based UML tool (e.g., PlantUML, Nomnoml).
 */
public interface ClassDiagramScriptGenerationStrategy {

    /**
     * Generates a class diagram script from the given project's CRC cards.
     *
     * @param project the project containing CRC cards
     * @return the diagram script as a string
     */
    String generateScript(Project project);
}
