package com.reqspec.services.diagramgeneration;

/**
 * Parameterized Factory for {@link UseCaseScriptGenerationStrategy}.
 * Instantiates the correct generator based on the requested tool name,
 * enabling runtime extensibility without modifying caller code.
 */
public class UseCaseScriptGeneratorFactory {

    private UseCaseScriptGeneratorFactory() {
        // Utility class — not instantiable
    }

    /**
     * Creates the appropriate use case script generator for the given tool name.
     *
     * @param toolName the name of the diagram tool (e.g., "plantuml", "nomnoml")
     * @return the matching {@link UseCaseScriptGenerationStrategy}
     * @throws IllegalArgumentException if the tool name is not recognised
     */
    public static UseCaseScriptGenerationStrategy createGenerator(String toolName) {
        return switch (toolName.toLowerCase()) {
            case "plantuml" -> new PlantUmlUseCaseScriptGenerator();
            case "nomnoml"  -> new NomnomlUseCaseScriptGenerator();
            default -> throw new IllegalArgumentException("Unknown diagram tool: " + toolName);
        };
    }
}
