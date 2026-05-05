package com.reqspec.services.diagramgeneration;

import com.reqspec.domain.Actor;
import com.reqspec.domain.Project;
import com.reqspec.domain.UseCase;

/**
 * Ftiaxnei Nomnoml use case diagram.
 * Edw vazoume to syntax pou katalavainei to Nomnoml.
 */
public class NomnomlUseCaseScriptGenerator extends AbstractUseCaseScriptGenerator {

    @Override
    protected void appendHeader(StringBuilder script, Project project) {
        // To diagram paei deksia gia na fainontai kalutera actors kai use cases.
        script.append("#direction: right\n");
        script.append("#title: ").append(project.getName()).append(" - Use Case Diagram\n\n");
    }

    @Override
    protected void appendActors(StringBuilder script, Project project) {
        for (Actor actor : project.getActors()) {
            // To <actor> leei sto Nomnoml na to deixei san actor.
            script.append("[<actor> ").append(actor.getName()).append("]\n");
        }
        script.append("\n");
    }

    @Override
    protected void appendUseCases(StringBuilder script, Project project) {
        for (UseCase useCase : project.getUseCases()) {
            // Ta use cases einai apla boxes sto Nomnoml.
            script.append("[").append(useCase.getTitle()).append("]\n");
        }
        script.append("\n");
    }

    @Override
    protected void appendRelationships(StringBuilder script, Project project) {
        for (UseCase useCase : project.getUseCases()) {
            // Pernane mono oi actors pou exoun sundethei me auto to use case.
            for (Actor actor : useCase.getActors()) {
                // Actor pros use case me velos.
                script.append("[").append(actor.getName()).append("] -> [")
                      .append(useCase.getTitle()).append("]\n");
            }
        }
    }

    @Override
    protected void appendFooter(StringBuilder script) {
        // To Nomnoml den xreiazetai footer.
    }
}
