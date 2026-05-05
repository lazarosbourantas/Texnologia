package com.reqspec.controllers;

import com.reqspec.domain.Project;
import com.reqspec.domain.User;
import com.reqspec.services.ProjectsService;
import com.reqspec.services.UserService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Controller gia tis selides twn projects.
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

    @RequestMapping("")
    public String listProjects(@AuthenticationPrincipal UserDetails principal, Model model) {
        // Pairnoume ton logged in xrhsth gia ta dika tou projects.
        User user = userService.findByUsername(principal.getUsername());
        List<Project> projects = projectsService.findProjectsByOwner(user.getId());
        model.addAttribute("projects", projects);
        return "projects/list";
    }

    @RequestMapping("/new")
    public String showCreateForm() {
        // Aplws anoigei h forma gia neo project.
        return "projects/create";
    }

    @RequestMapping("/save")
    public String createProject(@AuthenticationPrincipal UserDetails principal,
                                 @RequestParam String name,
                                 @RequestParam(required = false) String description,
                                 RedirectAttributes redirectAttributes) {
        // To project ftiaxnetai gia ton logged in xrhsth.
        User owner = userService.findByUsername(principal.getUsername());
        Project project = projectsService.createProject(name, description, owner);
        redirectAttributes.addFlashAttribute("successMessage",
                "Project \"" + project.getName() + "\" created.");
        return "redirect:/projects";
    }

    @RequestMapping("/{id}")
    public String viewProject(@PathVariable Long id,
                               @AuthenticationPrincipal UserDetails principal,
                               Model model) {
        // An den einai owner, ton gyrname sth lista twn projects.
        if (!projectsService.isOwner(id, principal.getUsername())) {
            return "redirect:/projects";
        }
        Project project = projectsService.findProjectById(id);
        model.addAttribute("project", project);
        return "projects/view";
    }

    @RequestMapping("/{id}/delete")
    public String deleteProject(@PathVariable Long id,
                                 @AuthenticationPrincipal UserDetails principal,
                                 RedirectAttributes redirectAttributes) {
        // Kai sth diagrafh ksanakanoume owner check gia asfaleia.
        if (!projectsService.isOwner(id, principal.getUsername())) {
            return "redirect:/projects";
        }
        projectsService.deleteProject(id);
        redirectAttributes.addFlashAttribute("successMessage", "Project deleted.");
        return "redirect:/projects";
    }
}
