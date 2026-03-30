package com.reqspec.controllers;

import com.reqspec.domain.Actor;
import com.reqspec.services.ActorService;
import com.reqspec.services.ProjectsService;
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

/**
 * Handles actor creation, editing, and deletion within a project.
 */
@Controller
@RequestMapping("/projects/{projectId}/actors")
public class ActorController {

    private final ActorService actorService;
    private final ProjectsService projectsService;

    public ActorController(ActorService actorService, ProjectsService projectsService) {
        this.actorService = actorService;
        this.projectsService = projectsService;
    }

    @GetMapping("/new")
    public String showCreateForm(@PathVariable Long projectId,
                                  @AuthenticationPrincipal UserDetails principal,
                                  Model model) {
        if (!projectsService.isOwner(projectId, principal.getUsername())) {
            return "redirect:/projects";
        }
        model.addAttribute("projectId", projectId);
        return "actors/create";
    }

    @PostMapping
    public String createActor(@PathVariable Long projectId,
                               @AuthenticationPrincipal UserDetails principal,
                               @RequestParam String name,
                               @RequestParam(required = false) String description,
                               RedirectAttributes redirectAttributes) {
        if (!projectsService.isOwner(projectId, principal.getUsername())) {
            return "redirect:/projects";
        }
        actorService.createActor(name, description, projectId);
        redirectAttributes.addFlashAttribute("successMessage", "Actor created.");
        return "redirect:/projects/" + projectId;
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long projectId,
                                @PathVariable Long id,
                                @AuthenticationPrincipal UserDetails principal,
                                Model model) {
        if (!projectsService.isOwner(projectId, principal.getUsername())) {
            return "redirect:/projects";
        }
        Actor actor = actorService.findActorById(id);
        model.addAttribute("actor", actor);
        model.addAttribute("projectId", projectId);
        return "actors/edit";
    }

    @PostMapping("/{id}")
    public String updateActor(@PathVariable Long projectId,
                               @PathVariable Long id,
                               @AuthenticationPrincipal UserDetails principal,
                               @RequestParam String name,
                               @RequestParam(required = false) String description,
                               RedirectAttributes redirectAttributes) {
        if (!projectsService.isOwner(projectId, principal.getUsername())) {
            return "redirect:/projects";
        }
        actorService.updateActor(id, name, description);
        redirectAttributes.addFlashAttribute("successMessage", "Actor updated.");
        return "redirect:/projects/" + projectId;
    }

    @PostMapping("/{id}/delete")
    public String deleteActor(@PathVariable Long projectId,
                               @PathVariable Long id,
                               @AuthenticationPrincipal UserDetails principal,
                               RedirectAttributes redirectAttributes) {
        if (!projectsService.isOwner(projectId, principal.getUsername())) {
            return "redirect:/projects";
        }
        actorService.deleteActor(id);
        redirectAttributes.addFlashAttribute("successMessage", "Actor deleted.");
        return "redirect:/projects/" + projectId;
    }
}
