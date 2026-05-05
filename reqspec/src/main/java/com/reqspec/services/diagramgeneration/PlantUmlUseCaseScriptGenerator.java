package com.reqspec.services.diagramgeneration;

import com.reqspec.domain.Actor;
import com.reqspec.domain.Project;
import com.reqspec.domain.UseCase;

/**
 * Ftiaxnei PlantUML use case diagram.
 * Edw xreiazontai aliases gia na doulepsei swsta to syntax.
 */
public class PlantUmlUseCaseScriptGenerator extends AbstractUseCaseScriptGenerator {

    @Override
    protected void appendHeader(StringBuilder script, Project project) {
        // Anoigoume PlantUML kai vazoume kateuthunsh apo aristera pros deksia.
        script.append("@startuml\n");
        script.append("left to right direction\n");
        script.append("title \"").append(project.getName()).append(" - Use Case Diagram\"\n\n");
    }

    @Override
    protected void appendActors(StringBuilder script, Project project) {
        for (Actor actor : project.getActors()) {
            // To alias apofeugei provlimata an to onoma exei kena h sumvola.
            String alias = toAlias(actor.getName());
            script.append("actor \"").append(actor.getName()).append("\" as ").append(alias).append("\n");
        }
        script.append("\n");
    }

    @Override
    protected void appendUseCases(StringBuilder script, Project project) {
        // To rectangle deixnei ta use cases mesa sta oria tou project.
        script.append("rectangle \"").append(project.getName()).append("\" {\n");
        for (UseCase useCase : project.getUseCases()) {
            // Kai edw theloume alias giati oi titloi exoun suxna kena.
            String alias = toAlias(useCase.getTitle());
            script.append("  usecase \"").append(useCase.getTitle())
                  .append("\" as ").append(alias).append("\n");
        }
        script.append("}\n\n");
    }

    @Override
    protected void appendRelationships(StringBuilder script, Project project) {
        for (UseCase useCase : project.getUseCases()) {
            // Kratame to idio alias pou ftiaxthke gia to use case.
            String ucAlias = toAlias(useCase.getTitle());
            for (Actor actor : useCase.getActors()) {
                // H sxesh grafei alias me alias, oxi ta pragmatika onomata.
                String actorAlias = toAlias(actor.getName());
                script.append(actorAlias).append(" --> ").append(ucAlias).append("\n");
            }
        }
    }

    @Override
    protected void appendFooter(StringBuilder script) {
        // Kleinei to PlantUML block.
        script.append("\n@enduml\n");
    }

    private String toAlias(String name) {
        // Krataei mono grammata kai arithmous, ta alla ginontai underscores.
        return name.replaceAll("[^a-zA-Z0-9]", "_");
    }
}
