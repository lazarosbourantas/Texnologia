package com.reqspec.services.diagramgeneration;

/**
 * Parameterized Factory gia ClassDiagramScriptGenerationStrategy.
 * Ftiaxnei ton swsto generator me vash to tool name pou zhththhke,
 * wste na exoume runtime extensibility xwris allages ston caller code.
 */
public class ClassDiagramScriptGeneratorFactory {

    private ClassDiagramScriptGeneratorFactory() {
        // Utility class: den ginetai instantiate.
    }

    /**
     * Ftiaxnei ton katallhlo class diagram script generator gia to tool name.
     */
    public static ClassDiagramScriptGenerationStrategy createGenerator(String toolName) {
        return switch (toolName.toLowerCase()) {
            case "plantuml" -> new PlantUmlClassDiagramScriptGenerator();
            case "nomnoml"  -> new NomnomlClassDiagramScriptGenerator();
            default -> throw new IllegalArgumentException("Unknown diagram tool: " + toolName);
        };
    }
}
