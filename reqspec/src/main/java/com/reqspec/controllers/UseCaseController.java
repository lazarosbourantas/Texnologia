package com.reqspec.controllers;

import com.reqspec.domain.Actor;
import com.reqspec.domain.CRCCard;
import com.reqspec.domain.UseCase;
import com.reqspec.services.ActorService;
import com.reqspec.services.CRCCardService;
import com.reqspec.services.ProjectsService;
import com.reqspec.services.UseCaseService;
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
 * Handles use case creation, viewing, editing, and deletion within a project.
 */
@Controller
@RequestMapping("/projects/{projectId}/usecases")
public class UseCaseController {

    private final UseCaseService useCaseService;
    private final ActorService actorService;
    private final CRCCardService crcCardService;
    private final ProjectsService projectsService;

    public UseCaseController(UseCaseService useCaseService,
                              ActorService actorService,
                              CRCCardService crcCardService,
                              ProjectsService projectsService) {
        this.useCaseService = useCaseService;
        this.actorService = actorService;
        this.crcCardService = crcCardService;
        this.projectsService = projectsService;
    }

    @GetMapping("/new")
    public String showCreateForm(@PathVariable Long projectId,
                                  @AuthenticationPrincipal UserDetails principal,
                                  Model model) {
        if (!projectsService.isOwner(projectId, principal.getUsername())) {
            return "redirect:/projects";
        }
        List<Actor> actors = actorService.findActorsByProject(projectId);
        model.addAttribute("projectId", projectId);
        model.addAttribute("actors", actors);
        return "usecases/create";
    }

    @PostMapping
    public String createUseCase(@PathVariable Long projectId,
                                 @AuthenticationPrincipal UserDetails principal,
                                 @RequestParam String title,
                                 @RequestParam(required = false) String preconditions,
                                 @RequestParam(required = false) String mainFlow,
                                 @RequestParam(required = false) String alternativeFlow,
                                 @RequestParam(required = false) String postconditions,
                                 @RequestParam(required = false) List<Long> actorIds,
                                 RedirectAttributes redirectAttributes) {
        if (!projectsService.isOwner(projectId, principal.getUsername())) {
            return "redirect:/projects";
        }
        useCaseService.createUseCase(title, preconditions, mainFlow,
                alternativeFlow, postconditions, projectId, actorIds);
        redirectAttributes.addFlashAttribute("successMessage", "Use case created.");
        return "redirect:/projects/" + projectId;
    }

    @GetMapping("/{id}")
    public String viewUseCase(@PathVariable Long projectId,
                               @PathVariable Long id,
                               @AuthenticationPrincipal UserDetails principal,
                               Model model) {
        if (!projectsService.isOwner(projectId, principal.getUsername())) {
            return "redirect:/projects";
        }
        UseCase useCase = useCaseService.findUseCaseById(id);
        model.addAttribute("useCase", useCase);
        model.addAttribute("projectId", projectId);
        return "usecases/view";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long projectId,
                                @PathVariable Long id,
                                @AuthenticationPrincipal UserDetails principal,
                                Model model) {
        if (!projectsService.isOwner(projectId, principal.getUsername())) {
            return "redirect:/projects";
        }
        UseCase useCase = useCaseService.findUseCaseById(id);
        List<Actor> allActors = actorService.findActorsByProject(projectId);
        List<CRCCard> allCRCCards = crcCardService.findCRCCardsByProject(projectId);
        model.addAttribute("useCase", useCase);
        model.addAttribute("allActors", allActors);
        model.addAttribute("allCRCCards", allCRCCards);
        model.addAttribute("projectId", projectId);
        return "usecases/edit";
    }

    @PostMapping("/{id}")
    public String updateUseCase(@PathVariable Long projectId,
                                 @PathVariable Long id,
                                 @AuthenticationPrincipal UserDetails principal,
                                 @RequestParam String title,
                                 @RequestParam(required = false) String preconditions,
                                 @RequestParam(required = false) String mainFlow,
                                 @RequestParam(required = false) String alternativeFlow,
                                 @RequestParam(required = false) String postconditions,
                                 @RequestParam(required = false) List<Long> actorIds,
                                 @RequestParam(required = false) List<Long> crcCardIds,
                                 RedirectAttributes redirectAttributes) {
        if (!projectsService.isOwner(projectId, principal.getUsername())) {
            return "redirect:/projects";
        }
        useCaseService.updateUseCase(id, title, preconditions, mainFlow,
                alternativeFlow, postconditions, actorIds, crcCardIds);
        redirectAttributes.addFlashAttribute("successMessage", "Use case updated.");
        return "redirect:/projects/" + projectId + "/usecases/" + id;
    }

    @PostMapping("/{id}/delete")
    public String deleteUseCase(@PathVariable Long projectId,
                                 @PathVariable Long id,
                                 @AuthenticationPrincipal UserDetails principal,
                                 RedirectAttributes redirectAttributes) {
        if (!projectsService.isOwner(projectId, principal.getUsername())) {
            return "redirect:/projects";
        }
        useCaseService.deleteUseCase(id);
        redirectAttributes.addFlashAttribute("successMessage", "Use case deleted.");
        return "redirect:/projects/" + projectId;
    }
}
