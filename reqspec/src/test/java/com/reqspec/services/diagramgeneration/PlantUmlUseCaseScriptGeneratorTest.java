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
 * Tests gia tous diagram generators kai ta factories.
 * Xrhsimopoioume mikro project gia na elegxoume to script.
 */
class PlantUmlUseCaseScriptGeneratorTest {

    private Project project;
    private Actor actor;
    private UseCase useCase;

    @BeforeEach
    void setUp() {
        // Ftiaxnoume ena mikro project me owner, actor kai use case.
        User owner = new User("alice", "pass", "alice@test.com", "Alice");
        project = new Project("MyProject", "A test project");
        project.setOwner(owner);

        actor = new Actor("Customer", "Primary user");
        actor.setProject(project);

        useCase = new UseCase("Place Order");
        useCase.setProject(project);
        // O actor sundeetai me to use case gia na bgei relationship sto script.
        useCase.setActors(List.of(actor));

        // Vazoume ta objects kai mesa sto project giati apo ekei ta diavazei o generator.
        project.getActors().add(actor);
        project.getUseCases().add(useCase);
    }

    @Test
    void plantUmlUseCaseGenerator_producesValidScript() {
        // To factory prepei na dialeksei PlantUML generator apo to string.
        UseCaseScriptGenerationStrategy generator =
                UseCaseScriptGeneratorFactory.createGenerator("plantuml");
        String script = generator.generateScript(project);

        // Elegxoume ta vasika kommatia pou prepei na uparxoun sto PlantUML.
        assertThat(script).contains("@startuml");
        assertThat(script).contains("@enduml");
        assertThat(script).contains("actor \"Customer\"");
        assertThat(script).contains("usecase \"Place Order\"");
        assertThat(script).contains("Customer --> Place_Order");
    }

    @Test
    void nomnomlUseCaseGenerator_producesValidScript() {
        // Edw to idio project prepei na vgalei Nomnoml syntax.
        UseCaseScriptGenerationStrategy generator =
                UseCaseScriptGeneratorFactory.createGenerator("nomnoml");
        String script = generator.generateScript(project);

        assertThat(script).contains("#direction: right");
        assertThat(script).contains("[<actor> Customer]");
        assertThat(script).contains("[Place Order]");
        assertThat(script).contains("[Customer] -> [Place Order]");
        // To Nomnoml den exei @enduml footer.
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
        // Agnwsto tool prepei na petaksei error kai gia ta duo factories.
        assertThatThrownBy(() -> UseCaseScriptGeneratorFactory.createGenerator("visio"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Unknown diagram tool");

        assertThatThrownBy(() -> ClassDiagramScriptGeneratorFactory.createGenerator("mermaid"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Unknown diagram tool");
    }
}
