package com.reqspec.services.diagramgeneration;

import com.reqspec.domain.Project;

/**
 * Strategy interface gia class diagram script generation.
 * Kathe concrete implementation paragei script gia sugkekrimeno
 * text-based UML tool, px PlantUML h Nomnoml.
 */
public interface ClassDiagramScriptGenerationStrategy {

    /**
     * Ftiaxnei class diagram script apo ta CRC cards tou project.
     */
    String generateScript(Project project);
}
