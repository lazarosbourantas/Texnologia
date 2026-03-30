package com.reqspec.services.diagramgeneration;

import com.reqspec.domain.Actor;
import com.reqspec.domain.Project;
import com.reqspec.domain.UseCase;

/**
 * Generates PlantUML use case diagram scripts.
 * Implements the tool-specific steps of the Template Method defined in
 * {@link AbstractUseCaseScriptGenerator}.
 */
public class PlantUmlUseCaseScriptGenerator extends AbstractUseCaseScriptGenerator {

    @Override
    protected void appendHeader(StringBuilder script, Project project) {
        script.append("@startuml\n");
        script.append("left to right direction\n");
        script.append("title \"").append(project.getName()).append(" - Use Case Diagram\"\n\n");
    }

    @Override
    protected void appendActors(StringBuilder script, Project project) {
        for (Actor actor : project.getActors()) {
            String alias = toAlias(actor.getName());
            script.append("actor \"").append(actor.getName()).append("\" as ").append(alias).append("\n");
        }
        script.append("\n");
    }

    @Override
    protected void appendUseCases(StringBuilder script, Project project) {
        script.append("rectangle \"").append(project.getName()).append("\" {\n");
        for (UseCase useCase : project.getUseCases()) {
            String alias = toAlias(useCase.getTitle());
            script.append("  usecase \"").append(useCase.getTitle())
                  .append("\" as ").append(alias).append("\n");
        }
        script.append("}\n\n");
    }

    @Override
    protected void appendRelationships(StringBuilder script, Project project) {
        for (UseCase useCase : project.getUseCases()) {
            String ucAlias = toAlias(useCase.getTitle());
            for (Actor actor : useCase.getActors()) {
                String actorAlias = toAlias(actor.getName());
                script.append(actorAlias).append(" --> ").append(ucAlias).append("\n");
            }
        }
    }

    @Override
    protected void appendFooter(StringBuilder script) {
        script.append("\n@enduml\n");
    }

    private String toAlias(String name) {
        return name.replaceAll("[^a-zA-Z0-9]", "_");
    }
}
