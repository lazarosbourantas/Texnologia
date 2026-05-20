package com.reqspec.controllers;

import com.reqspec.domain.CRCCard;
import com.reqspec.services.CRCCardService;
import com.reqspec.services.ProjectsService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/projects/{projectId}/crccards")
public class CRCCardController {

    private final CRCCardService crcCardService;
    private final ProjectsService projectsService;

    public CRCCardController(CRCCardService crcCardService, ProjectsService projectsService) {
        this.crcCardService = crcCardService;
        this.projectsService = projectsService;
    }

    @RequestMapping("/new")
    public String showCreateForm(@PathVariable Long projectId,
                                  @AuthenticationPrincipal UserDetails principal,
                                  Model model) {
        // An den einai diko tou project, den anoigoume th forma.
        if (!projectsService.isOwner(projectId, principal.getUsername())) {
            return "redirect:/projects";
        }
        // Kratame to projectId gia to submit ths formas.
        model.addAttribute("projectId", projectId);
        return "crccards/create";
    }

    @RequestMapping("/save")
    public String createCRCCard(@PathVariable Long projectId,
                                 @AuthenticationPrincipal UserDetails principal,
                                 @RequestParam String className,
                                 @RequestParam(required = false) String responsibilities,
                                 @RequestParam(required = false) String collaborations,
                                 RedirectAttributes redirectAttributes) {
        // Ksana owner check sto submit ths formas.
        if (!projectsService.isOwner(projectId, principal.getUsername())) {
            return "redirect:/projects";
        }
        // To service ftiaxnei to card kai to sundeei me to project.
        crcCardService.createCRCCard(className, responsibilities, collaborations, projectId);
        redirectAttributes.addFlashAttribute("successMessage", "CRC card created.");
        return "redirect:/projects/" + projectId;
    }

    @RequestMapping("/{id}")
    public String viewCRCCard(@PathVariable Long projectId,
                               @PathVariable Long id,
                               @AuthenticationPrincipal UserDetails principal,
                               Model model) {
        // Prostateuei apo direct url me allo projectId.
        if (!projectsService.isOwner(projectId, principal.getUsername())) {
            return "redirect:/projects";
        }
        CRCCard card = crcCardService.findCRCCardByIdAndProject(id, projectId);
        model.addAttribute("card", card);
        // To projectId xreiazetai gia links pisw sto project.
        model.addAttribute("projectId", projectId);
        return "crccards/view";
    }

    @RequestMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long projectId,
                                @PathVariable Long id,
                                @AuthenticationPrincipal UserDetails principal,
                                Model model) {
        if (!projectsService.isOwner(projectId, principal.getUsername())) {
            return "redirect:/projects";
        }
        // Sto edit fortwnoume to card meta ton owner elegxo.
        // Fortwnoume to card gia na gemisei h edit forma.
        CRCCard card = crcCardService.findCRCCardByIdAndProject(id, projectId);
        model.addAttribute("card", card);
        model.addAttribute("projectId", projectId);
        return "crccards/edit";
    }

    @RequestMapping("/{id}/save")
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
        // Ta optional pedia mporei na erthoun null apo th forma.
        crcCardService.updateCRCCard(id, projectId, className, responsibilities, collaborations);
        redirectAttributes.addFlashAttribute("successMessage", "CRC card updated.");
        return "redirect:/projects/" + projectId + "/crccards/" + id;
    }

    @RequestMapping("/{id}/delete")
    public String deleteCRCCard(@PathVariable Long projectId,
                                 @PathVariable Long id,
                                 @AuthenticationPrincipal UserDetails principal,
                                 RedirectAttributes redirectAttributes) {
        // Elegxos prin th diagrafh gia na mhn diagraftei card allou project.
        if (!projectsService.isOwner(projectId, principal.getUsername())) {
            return "redirect:/projects";
        }
        crcCardService.deleteCRCCard(id, projectId);
        redirectAttributes.addFlashAttribute("successMessage", "CRC card deleted.");
        return "redirect:/projects/" + projectId;
    }
}
