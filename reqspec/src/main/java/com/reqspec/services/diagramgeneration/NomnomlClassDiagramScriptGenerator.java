package com.reqspec.services.diagramgeneration;

import com.reqspec.domain.CRCCard;
import com.reqspec.domain.Project;

/**
 * Generates Nomnoml class diagram scripts from CRC cards.
 * Implements the tool-specific steps of the Template Method defined in
 * {@link AbstractClassDiagramScriptGenerator}.
 */
public class NomnomlClassDiagramScriptGenerator extends AbstractClassDiagramScriptGenerator {

    @Override
    protected void appendHeader(StringBuilder script, Project project) {
        script.append("#direction: down\n");
        script.append("#title: ").append(project.getName()).append(" - Class Diagram\n\n");
    }

    @Override
    protected void appendClasses(StringBuilder script, Project project) {
        for (CRCCard card : project.getCrcCards()) {
            script.append("[").append(card.getClassName()).append("|");
            if (card.getResponsibilities() != null && !card.getResponsibilities().isBlank()) {
                boolean first = true;
                for (String responsibility : card.getResponsibilities().split("\n")) {
                    String trimmed = responsibility.trim();
                    if (!trimmed.isEmpty()) {
                        if (!first) {
                            script.append(";");
                        }
                        script.append("\n  ").append(trimmed);
                        first = false;
                    }
                }
            }
            script.append("]\n\n");
        }
    }

    @Override
    protected void appendRelationships(StringBuilder script, Project project) {
        for (CRCCard card : project.getCrcCards()) {
            if (card.getCollaborations() != null && !card.getCollaborations().isBlank()) {
                for (String collaborator : card.getCollaborations().split(",")) {
                    String trimmed = collaborator.trim();
                    if (!trimmed.isEmpty()) {
                        script.append("[").append(card.getClassName()).append("] -> [")
                              .append(trimmed).append("]\n");
                    }
                }
            }
        }
    }

    @Override
    protected void appendFooter(StringBuilder script) {
        // Nomnoml has no footer
    }
}
