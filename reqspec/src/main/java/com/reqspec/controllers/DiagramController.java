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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Generates diagram scripts for use case and class diagrams
 * using the Strategy and Factory patterns.
 */
@Controller
@RequestMapping("/projects/{projectId}/diagrams")
public class DiagramController {

    private final ProjectsService projectsService;

    public DiagramController(ProjectsService projectsService) {
        this.projectsService = projectsService;
    }

    @GetMapping("/usecase")
    public String generateUseCaseDiagram(@PathVariable Long projectId,
                                          @RequestParam(defaultValue = "plantuml") String tool,
                                          @AuthenticationPrincipal UserDetails principal,
                                          Model model) {
        if (!projectsService.isOwner(projectId, principal.getUsername())) {
            return "redirect:/projects";
        }
        Project project = projectsService.findProjectById(projectId);
        UseCaseScriptGenerationStrategy generator =
                UseCaseScriptGeneratorFactory.createGenerator(tool);
        String script = generator.generateScript(project);
        model.addAttribute("project", project);
        model.addAttribute("script", script);
        model.addAttribute("tool", tool);
        model.addAttribute("diagramType", "Use Case Diagram");
        return "diagrams/usecase";
    }

    @GetMapping("/classdiagram")
    public String generateClassDiagram(@PathVariable Long projectId,
                                        @RequestParam(defaultValue = "plantuml") String tool,
                                        @AuthenticationPrincipal UserDetails principal,
                                        Model model) {
        if (!projectsService.isOwner(projectId, principal.getUsername())) {
            return "redirect:/projects";
        }
        Project project = projectsService.findProjectById(projectId);
        ClassDiagramScriptGenerationStrategy generator =
                ClassDiagramScriptGeneratorFactory.createGenerator(tool);
        String script = generator.generateScript(project);
        model.addAttribute("project", project);
        model.addAttribute("script", script);
        model.addAttribute("tool", tool);
        model.addAttribute("diagramType", "Class Diagram");
        return "diagrams/classdiagram";
    }
}
