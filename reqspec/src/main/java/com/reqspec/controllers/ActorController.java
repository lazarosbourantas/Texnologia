package com.reqspec.controllers;

import com.reqspec.domain.Actor;
import com.reqspec.services.ActorService;
import com.reqspec.services.ProjectsService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Controller gia actors mesa sto project.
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

    @RequestMapping("/new")
    public String showCreateForm(@PathVariable Long projectId,
                                  @AuthenticationPrincipal UserDetails principal,
                                  Model model) {
        // An den einai owner, den deixnoume th forma.
        if (!projectsService.isOwner(projectId, principal.getUsername())) {
            return "redirect:/projects";
        }
        // To projectId mpainei gia to submit ths formas.
        model.addAttribute("projectId", projectId);
        return "actors/create";
    }

    @RequestMapping("/save")
    public String createActor(@PathVariable Long projectId,
                               @AuthenticationPrincipal UserDetails principal,
                               @RequestParam String name,
                               @RequestParam(required = false) String description,
                               RedirectAttributes redirectAttributes) {
        // Ksana elegxos sto submit, gia na mhn perasei allo project.
        if (!projectsService.isOwner(projectId, principal.getUsername())) {
            return "redirect:/projects";
        }
        // To service vazei ton actor sto swsto project.
        actorService.createActor(name, description, projectId);
        redirectAttributes.addFlashAttribute("successMessage", "Actor created.");
        return "redirect:/projects/" + projectId;
    }

    @RequestMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long projectId,
                                @PathVariable Long id,
                                @AuthenticationPrincipal UserDetails principal,
                                Model model) {
        // To edit anoigei mono gia project tou xrhsth.
        if (!projectsService.isOwner(projectId, principal.getUsername())) {
            return "redirect:/projects";
        }
        // Fortwnoume ton actor gia na gemisei h edit forma.
        Actor actor = actorService.findActorById(id);
        model.addAttribute("actor", actor);
        // Kratame to projectId gia links kai submit.
        model.addAttribute("projectId", projectId);
        return "actors/edit";
    }

    @RequestMapping("/{id}/save")
    public String updateActor(@PathVariable Long projectId,
                               @PathVariable Long id,
                               @AuthenticationPrincipal UserDetails principal,
                               @RequestParam String name,
                               @RequestParam(required = false) String description,
                               RedirectAttributes redirectAttributes) {
        if (!projectsService.isOwner(projectId, principal.getUsername())) {
            return "redirect:/projects";
        }
        // Meta ton elegxo kanoume update mono ta pedia ths formas.
        // H perigrafh einai optional, opote mporei na einai null.
        actorService.updateActor(id, name, description);
        redirectAttributes.addFlashAttribute("successMessage", "Actor updated.");
        return "redirect:/projects/" + projectId;
    }

    @RequestMapping("/{id}/delete")
    public String deleteActor(@PathVariable Long projectId,
                               @PathVariable Long id,
                               @AuthenticationPrincipal UserDetails principal,
                               RedirectAttributes redirectAttributes) {
        // Prin th diagrafh ksanakoitame oti einai diko tou project.
        if (!projectsService.isOwner(projectId, principal.getUsername())) {
            return "redirect:/projects";
        }
        actorService.deleteActor(id);
        redirectAttributes.addFlashAttribute("successMessage", "Actor deleted.");
        return "redirect:/projects/" + projectId;
    }
}
