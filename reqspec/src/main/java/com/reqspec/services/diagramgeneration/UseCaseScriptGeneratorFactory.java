package com.reqspec.services.diagramgeneration;

/**
 * Parameterized Factory gia UseCaseScriptGenerationStrategy.
 * Ftiaxnei ton swsto generator me vash to tool name pou zhththhke,
 * wste na exoume runtime extensibility xwris allages ston caller code.
 */
public class UseCaseScriptGeneratorFactory {

    private UseCaseScriptGeneratorFactory() {
        // Utility class: den ginetai instantiate.
    }

    /**
     * Ftiaxnei ton katallhlo use case script generator gia to tool name.
     */
    public static UseCaseScriptGenerationStrategy createGenerator(String toolName) {
        return switch (toolName.toLowerCase()) {
            case "plantuml" -> new PlantUmlUseCaseScriptGenerator();
            case "nomnoml"  -> new NomnomlUseCaseScriptGenerator();
            default -> throw new IllegalArgumentException("Unknown diagram tool: " + toolName);
        };
    }
}
