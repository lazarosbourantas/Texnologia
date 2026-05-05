package com.reqspec.controllers;

import com.reqspec.domain.Project;
import com.reqspec.services.ProjectsService;
import com.reqspec.services.diagramgeneration.ClassDiagramScriptGenerationStrategy;
import com.reqspec.services.diagramgeneration.ClassDiagramScriptGeneratorFactory;
import com.reqspec.services.diagramgeneration.UseCaseScriptGenerationStrategy;
import com.reqspec.services.diagramgeneration.UseCaseScriptGeneratorFactory;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Controller gia diagram scripts.
 * Dialegoume generator analoga me to tool.
 */
@Controller
@RequestMapping("/projects/{projectId}/diagrams")
public class DiagramController {

    private final ProjectsService projectsService;

    public DiagramController(ProjectsService projectsService) {
        this.projectsService = projectsService;
    }

    @RequestMapping("/usecase")
    public String generateUseCaseDiagram(@PathVariable Long projectId,
                                          @RequestParam(defaultValue = "plantuml") String tool,
                                          @AuthenticationPrincipal UserDetails principal,
                                          Model model) {
        // Den ftiaxnoume diagram an to project den anhkei ston xrhsth.
        if (!projectsService.isOwner(projectId, principal.getUsername())) {
            return "redirect:/projects";
        }
        Project project = projectsService.findProjectById(projectId);
        // To factory dialegei PlantUML h allo tool apo to request param.
        UseCaseScriptGenerationStrategy generator =
                UseCaseScriptGeneratorFactory.createGenerator(tool);
        // To script mpainei sto model gia na to deiksei h selida.
        String script = generator.generateScript(project);
        model.addAttribute("project", project);
        model.addAttribute("script", script);
        model.addAttribute("tool", tool);
        model.addAttribute("diagramType", "Use Case Diagram");
        return "diagrams/usecase";
    }

    @RequestMapping("/classdiagram")
    public String generateClassDiagram(@PathVariable Long projectId,
                                        @RequestParam(defaultValue = "plantuml") String tool,
                                        @AuthenticationPrincipal UserDetails principal,
                                        Model model) {
        // Idio ownership check kai gia class diagram.
        if (!projectsService.isOwner(projectId, principal.getUsername())) {
            return "redirect:/projects";
        }
        Project project = projectsService.findProjectById(projectId);
        // Edw pairnoume generator gia class diagram, oxi use case.
        ClassDiagramScriptGenerationStrategy generator =
                ClassDiagramScriptGeneratorFactory.createGenerator(tool);
        String script = generator.generateScript(project);
        // Pernane sto view ta idia stoixeia me allo diagram type.
        model.addAttribute("project", project);
        model.addAttribute("script", script);
        model.addAttribute("tool", tool);
        model.addAttribute("diagramType", "Class Diagram");
        return "diagrams/classdiagram";
    }
}
