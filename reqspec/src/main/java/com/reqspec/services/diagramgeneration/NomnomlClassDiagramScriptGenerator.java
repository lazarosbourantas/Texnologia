package com.reqspec.services.diagramgeneration;

import com.reqspec.domain.CRCCard;
import com.reqspec.domain.Project;

/**
 * Ftiaxnei Nomnoml class diagram apo ta CRC cards.
 * Ta vimata einai idia me to template, apla edw einai gia Nomnoml.
 */
public class NomnomlClassDiagramScriptGenerator extends AbstractClassDiagramScriptGenerator {

    @Override
    protected void appendHeader(StringBuilder script, Project project) {
        // To Nomnoml thelei directives sthn arxh tou script.
        script.append("#direction: down\n");
        script.append("#title: ").append(project.getName()).append(" - Class Diagram\n\n");
    }

    @Override
    protected void appendClasses(StringBuilder script, Project project) {
        for (CRCCard card : project.getCrcCards()) {
            // Kathe CRC card ginetai ena box sto diagram.
            script.append("[").append(card.getClassName()).append("|");
            if (card.getResponsibilities() != null && !card.getResponsibilities().isBlank()) {
                // Xwrizoume responsibilities se grammes kai petame tis kenes.
                boolean first = true;
                for (String responsibility : card.getResponsibilities().split("\n")) {
                    String trimmed = responsibility.trim();
                    if (!trimmed.isEmpty()) {
                        // Sto Nomnoml to ; xwrizei tis grammes mesa sto class box.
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
                // Ta collaborations einai comma separated, opote ta spame edw.
                for (String collaborator : card.getCollaborations().split(",")) {
                    String trimmed = collaborator.trim();
                    if (!trimmed.isEmpty()) {
                        // Gia kathe collaborator vgazoume ena velaki.
                        script.append("[").append(card.getClassName()).append("] -> [")
                              .append(trimmed).append("]\n");
                    }
                }
            }
        }
    }

    @Override
    protected void appendFooter(StringBuilder script) {
        // To Nomnoml den xreiazetai kleisimo sto telos.
    }
}
