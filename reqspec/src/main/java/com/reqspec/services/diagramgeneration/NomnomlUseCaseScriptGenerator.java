package com.reqspec.services.diagramgeneration;

import com.reqspec.domain.Actor;
import com.reqspec.domain.Project;
import com.reqspec.domain.UseCase;

/**
 * Generates Nomnoml use case diagram scripts.
 * Implements the tool-specific steps of the Template Method defined in
 * {@link AbstractUseCaseScriptGenerator}.
 */
public class NomnomlUseCaseScriptGenerator extends AbstractUseCaseScriptGenerator {

    @Override
    protected void appendHeader(StringBuilder script, Project project) {
        script.append("#direction: right\n");
        script.append("#title: ").append(project.getName()).append(" - Use Case Diagram\n\n");
    }

    @Override
    protected void appendActors(StringBuilder script, Project project) {
        for (Actor actor : project.getActors()) {
            script.append("[<actor> ").append(actor.getName()).append("]\n");
        }
        script.append("\n");
    }

    @Override
    protected void appendUseCases(StringBuilder script, Project project) {
        for (UseCase useCase : project.getUseCases()) {
            script.append("[").append(useCase.getTitle()).append("]\n");
        }
        script.append("\n");
    }

    @Override
    protected void appendRelationships(StringBuilder script, Project project) {
        for (UseCase useCase : project.getUseCases()) {
            for (Actor actor : useCase.getActors()) {
                script.append("[").append(actor.getName()).append("] -> [")
                      .append(useCase.getTitle()).append("]\n");
            }
        }
    }

    @Override
    protected void appendFooter(StringBuilder script) {
        // Nomnoml has no footer
    }
}
