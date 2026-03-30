package com.reqspec.services.diagramgeneration;

import com.reqspec.domain.Actor;
import com.reqspec.domain.Project;
import com.reqspec.domain.UseCase;
import com.reqspec.domain.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Unit tests for the PlantUML and Nomnoml diagram generators
 * as well as the Factory classes.
 */
class PlantUmlUseCaseScriptGeneratorTest {

    private Project project;
    private Actor actor;
    private UseCase useCase;

    @BeforeEach
    void setUp() {
        User owner = new User("alice", "pass", "alice@test.com", "Alice");
        project = new Project("MyProject", "A test project");
        project.setOwner(owner);

        actor = new Actor("Customer", "Primary user");
        actor.setProject(project);

        useCase = new UseCase("Place Order");
        useCase.setProject(project);
        useCase.setActors(List.of(actor));

        project.getActors().add(actor);
        project.getUseCases().add(useCase);
    }

    @Test
    void plantUmlUseCaseGenerator_producesValidScript() {
        UseCaseScriptGenerationStrategy generator =
                UseCaseScriptGeneratorFactory.createGenerator("plantuml");
        String script = generator.generateScript(project);

        assertThat(script).contains("@startuml");
        assertThat(script).contains("@enduml");
        assertThat(script).contains("actor \"Customer\"");
        assertThat(script).contains("usecase \"Place Order\"");
        assertThat(script).contains("Customer --> Place_Order");
    }

    @Test
    void nomnomlUseCaseGenerator_producesValidScript() {
        UseCaseScriptGenerationStrategy generator =
                UseCaseScriptGeneratorFactory.createGenerator("nomnoml");
        String script = generator.generateScript(project);

        assertThat(script).contains("#direction: right");
        assertThat(script).contains("[<actor> Customer]");
        assertThat(script).contains("[Place Order]");
        assertThat(script).contains("[Customer] -> [Place Order]");
        assertThat(script).doesNotContain("@enduml");
    }

    @Test
    void plantUmlClassDiagramGenerator_producesValidScript() {
        com.reqspec.domain.CRCCard card = new com.reqspec.domain.CRCCard(
                "Order", "processPayment\nvalidateItems", "PaymentService, InventoryService");
        card.setProject(project);
        project.getCrcCards().add(card);

        ClassDiagramScriptGenerationStrategy generator =
                ClassDiagramScriptGeneratorFactory.createGenerator("plantuml");
        String script = generator.generateScript(project);

        assertThat(script).contains("@startuml");
        assertThat(script).contains("class Order");
        assertThat(script).contains("Order --> PaymentService");
        assertThat(script).contains("Order --> InventoryService");
        assertThat(script).contains("@enduml");
    }

    @Test
    void nomnomlClassDiagramGenerator_producesValidScript() {
        com.reqspec.domain.CRCCard card = new com.reqspec.domain.CRCCard(
                "Order", "processPayment", "PaymentService");
        card.setProject(project);
        project.getCrcCards().add(card);

        ClassDiagramScriptGenerationStrategy generator =
                ClassDiagramScriptGeneratorFactory.createGenerator("nomnoml");
        String script = generator.generateScript(project);

        assertThat(script).contains("[Order|");
        assertThat(script).contains("[Order] -> [PaymentService]");
    }

    @Test
    void factory_throwsForUnknownTool() {
        assertThatThrownBy(() -> UseCaseScriptGeneratorFactory.createGenerator("visio"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Unknown diagram tool");

        assertThatThrownBy(() -> ClassDiagramScriptGeneratorFactory.createGenerator("mermaid"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Unknown diagram tool");
    }
}
