package com.reqspec.controllers;

import com.reqspec.domain.Project;
import com.reqspec.domain.User;
import com.reqspec.services.ProjectsService;
import com.reqspec.services.UserService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Handles project listing, creation, viewing, and deletion.
 */
@Controller
@RequestMapping("/projects")
public class ProjectsController {

    private final ProjectsService projectsService;
    private final UserService userService;

    public ProjectsController(ProjectsService projectsService, UserService userService) {
        this.projectsService = projectsService;
        this.userService = userService;
    }

    @GetMapping
    public String listProjects(@AuthenticationPrincipal UserDetails principal, Model model) {
        User user = userService.findByUsername(principal.getUsername());
        List<Project> projects = projectsService.findProjectsByOwner(user.getId());
        model.addAttribute("projects", projects);
        return "projects/list";
    }

    @GetMapping("/new")
    public String showCreateForm() {
        return "projects/create";
    }

    @PostMapping
    public String createProject(@AuthenticationPrincipal UserDetails principal,
                                 @RequestParam String name,
                                 @RequestParam(required = false) String description,
                                 RedirectAttributes redirectAttributes) {
        User owner = userService.findByUsername(principal.getUsername());
        Project project = projectsService.createProject(name, description, owner);
        redirectAttributes.addFlashAttribute("successMessage",
                "Project \"" + project.getName() + "\" created.");
        return "redirect:/projects";
    }

    @GetMapping("/{id}")
    public String viewProject(@PathVariable Long id,
                               @AuthenticationPrincipal UserDetails principal,
                               Model model) {
        if (!projectsService.isOwner(id, principal.getUsername())) {
            return "redirect:/projects";
        }
        Project project = projectsService.findProjectById(id);
        model.addAttribute("project", project);
        return "projects/view";
    }

    @PostMapping("/{id}/delete")
    public String deleteProject(@PathVariable Long id,
                                 @AuthenticationPrincipal UserDetails principal,
                                 RedirectAttributes redirectAttributes) {
        if (!projectsService.isOwner(id, principal.getUsername())) {
            return "redirect:/projects";
        }
        projectsService.deleteProject(id);
        redirectAttributes.addFlashAttribute("successMessage", "Project deleted.");
        return "redirect:/projects";
    }
}
