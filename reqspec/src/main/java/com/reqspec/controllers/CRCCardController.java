package com.reqspec.controllers;

import com.reqspec.domain.CRCCard;
import com.reqspec.services.CRCCardService;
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
 * Handles CRC card creation, viewing, editing, and deletion within a project.
 */
@Controller
@RequestMapping("/projects/{projectId}/crccards")
public class CRCCardController {

    private final CRCCardService crcCardService;
    private final ProjectsService projectsService;

    public CRCCardController(CRCCardService crcCardService, ProjectsService projectsService) {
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
        model.addAttribute("projectId", projectId);
        return "crccards/create";
    }

    @PostMapping
    public String createCRCCard(@PathVariable Long projectId,
                                 @AuthenticationPrincipal UserDetails principal,
                                 @RequestParam String className,
                                 @RequestParam(required = false) String responsibilities,
                                 @RequestParam(required = false) String collaborations,
                                 RedirectAttributes redirectAttributes) {
        if (!projectsService.isOwner(projectId, principal.getUsername())) {
            return "redirect:/projects";
        }
        crcCardService.createCRCCard(className, responsibilities, collaborations, projectId);
        redirectAttributes.addFlashAttribute("successMessage", "CRC card created.");
        return "redirect:/projects/" + projectId;
    }

    @GetMapping("/{id}")
    public String viewCRCCard(@PathVariable Long projectId,
                               @PathVariable Long id,
                               @AuthenticationPrincipal UserDetails principal,
                               Model model) {
        if (!projectsService.isOwner(projectId, principal.getUsername())) {
            return "redirect:/projects";
        }
        CRCCard card = crcCardService.findCRCCardById(id);
        model.addAttribute("card", card);
        model.addAttribute("projectId", projectId);
        return "crccards/view";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long projectId,
                                @PathVariable Long id,
                                @AuthenticationPrincipal UserDetails principal,
                                Model model) {
        if (!projectsService.isOwner(projectId, principal.getUsername())) {
            return "redirect:/projects";
        }
        CRCCard card = crcCardService.findCRCCardById(id);
        model.addAttribute("card", card);
        model.addAttribute("projectId", projectId);
        return "crccards/edit";
    }

    @PostMapping("/{id}")
    public String updateCRCCard(@PathVariable Long projectId,
                                 @PathVariable Long id,
                                 @AuthenticationPrincipal UserDetails principal,
                                 @RequestParam String className,
                                 @RequestParam(required = false) String responsibilities,
                                 @RequestParam(required = false) String collaborations,
                                 RedirectAttributes redirectAttributes) {
        if (!projectsService.isOwner(projectId, principal.getUsername())) {
            return "redirect:/projects";
        }
        crcCardService.updateCRCCard(id, className, responsibilities, collaborations);
        redirectAttributes.addFlashAttribute("successMessage", "CRC card updated.");
        return "redirect:/projects/" + projectId + "/crccards/" + id;
    }

    @PostMapping("/{id}/delete")
    public String deleteCRCCard(@PathVariable Long projectId,
                                 @PathVariable Long id,
                                 @AuthenticationPrincipal UserDetails principal,
                                 RedirectAttributes redirectAttributes) {
        if (!projectsService.isOwner(projectId, principal.getUsername())) {
            return "redirect:/projects";
        }
        crcCardService.deleteCRCCard(id);
        redirectAttributes.addFlashAttribute("successMessage", "CRC card deleted.");
        return "redirect:/projects/" + projectId;
    }
}
