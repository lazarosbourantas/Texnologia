package com.reqspec.services.diagramgeneration;

import com.reqspec.domain.CRCCard;
import com.reqspec.domain.Project;

/**
 * Ftiaxnei PlantUML class diagram apo CRC cards.
 * Edw grafetai to PlantUML syntax gia classes kai sxeseis.
 */
public class PlantUmlClassDiagramScriptGenerator extends AbstractClassDiagramScriptGenerator {

    @Override
    protected void appendHeader(StringBuilder script, Project project) {
        // Kathe PlantUML script prepei na anoigei me @startuml.
        script.append("@startuml\n");
        script.append("title \"").append(project.getName()).append(" - Class Diagram\"\n\n");
    }

    @Override
    protected void appendClasses(StringBuilder script, Project project) {
        for (CRCCard card : project.getCrcCards()) {
            // Kathe card to kanoume class me responsibilities san methods.
            script.append("class ").append(card.getClassName()).append(" {\n");
            if (card.getResponsibilities() != null && !card.getResponsibilities().isBlank()) {
                // Oi responsibilities mpainoun mia mia se ksexwristh grammh.
                for (String responsibility : card.getResponsibilities().split("\n")) {
                    String trimmed = responsibility.trim();
                    if (!trimmed.isEmpty()) {
                        // Afhnoume eksw tis kenes grammes apo textarea.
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
                // Ta collaborations erxontai me komma apo th forma.
                for (String collaborator : card.getCollaborations().split(",")) {
                    String trimmed = collaborator.trim();
                    if (!trimmed.isEmpty()) {
                        // Kathe collaboration ginetai mia sxesh sto diagram.
                        script.append(card.getClassName()).append(" --> ").append(trimmed)
                              .append(" : collaborates\n");
                    }
                }
            }
        }
    }

    @Override
    protected void appendFooter(StringBuilder script) {
        // Kleisimo pou apaitei to PlantUML.
        script.append("\n@enduml\n");
    }
}
