package com.reqspec.services.diagramgeneration;

import com.reqspec.domain.Project;

/**
 * Strategy interface gia use case diagram script generation.
 * Kathe concrete implementation paragei script gia sugkekrimeno
 * text-based UML tool, px PlantUML h Nomnoml.
 */
public interface UseCaseScriptGenerationStrategy {

    /**
     * Ftiaxnei diagram script apo ta use cases kai tous actors tou project.
     */
    String generateScript(Project project);
}
