package com.reqspec.services.diagramgeneration;

/**
 * Parameterized Factory for {@link ClassDiagramScriptGenerationStrategy}.
 * Instantiates the correct generator based on the requested tool name,
 * enabling runtime extensibility without modifying caller code.
 */
public class ClassDiagramScriptGeneratorFactory {

    private ClassDiagramScriptGeneratorFactory() {
        // Utility class — not instantiable
    }

    /**
     * Creates the appropriate class diagram script generator for the given tool name.
     *
     * @param toolName the name of the diagram tool (e.g., "plantuml", "nomnoml")
     * @return the matching {@link ClassDiagramScriptGenerationStrategy}
     * @throws IllegalArgumentException if the tool name is not recognised
     */
    public static ClassDiagramScriptGenerationStrategy createGenerator(String toolName) {
        return switch (toolName.toLowerCase()) {
            case "plantuml" -> new PlantUmlClassDiagramScriptGenerator();
            case "nomnoml"  -> new NomnomlClassDiagramScriptGenerator();
            default -> throw new IllegalArgumentException("Unknown diagram tool: " + toolName);
        };
    }
}
