package com.reqspec.services.diagramgeneration;

import com.reqspec.domain.CRCCard;
import com.reqspec.domain.Project;

/**
 * Generates PlantUML class diagram scripts from CRC cards.
 * Implements the tool-specific steps of the Template Method defined in
 * {@link AbstractClassDiagramScriptGenerator}.
 */
public class PlantUmlClassDiagramScriptGenerator extends AbstractClassDiagramScriptGenerator {

    @Override
    protected void appendHeader(StringBuilder script, Project project) {
        script.append("@startuml\n");
        script.append("title \"").append(project.getName()).append(" - Class Diagram\"\n\n");
    }

    @Override
    protected void appendClasses(StringBuilder script, Project project) {
        for (CRCCard card : project.getCrcCards()) {
            script.append("class ").append(card.getClassName()).append(" {\n");
            if (card.getResponsibilities() != null && !card.getResponsibilities().isBlank()) {
                for (String responsibility : card.getResponsibilities().split("\n")) {
                    String trimmed = responsibility.trim();
                    if (!trimmed.isEmpty()) {
                        script.append("  + ").append(trimmed).append("\n");
                    }
                }
            }
            script.append("}\n\n");
        }
    }

    @Override
    protected void appendRelationships(StringBuilder script, Project project) {
        for (CRCCard card : project.getCrcCards()) {
            if (card.getCollaborations() != null && !card.getCollaborations().isBlank()) {
                for (String collaborator : card.getCollaborations().split(",")) {
                    String trimmed = collaborator.trim();
                    if (!trimmed.isEmpty()) {
                        script.append(card.getClassName()).append(" --> ").append(trimmed)
                              .append(" : collaborates\n");
                    }
                }
            }
        }
    }

    @Override
    protected void appendFooter(StringBuilder script) {
        script.append("\n@enduml\n");
    }
}
