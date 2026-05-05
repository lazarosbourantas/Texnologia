package com.reqspec.controllers;

import com.reqspec.domain.User;
import com.reqspec.services.UserService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Controller gia profile tou xrhsth.
 */
@Controller
@RequestMapping("/profile")
public class ProfileController {

    private final UserService userService;

    public ProfileController(UserService userService) {
        this.userService = userService;
    }

    @RequestMapping("")
    public String showProfile(@AuthenticationPrincipal UserDetails principal, Model model) {
        // Pairnoume ton logged in xrhsth apo to principal.
        User user = userService.findByUsername(principal.getUsername());
        // To view xreiazetai olo to User kai oxi mono username.
        model.addAttribute("user", user);
        return "users/profile";
    }

    @RequestMapping("/save")
    public String updateProfile(@AuthenticationPrincipal UserDetails principal,
                                 @RequestParam String email,
                                 @RequestParam String fullName,
                                 @RequestParam(required = false) String password,
                                 RedirectAttributes redirectAttributes) {
        try {
            // To password mporei na einai keno.
            // To service apofasizei an tha allaksei.
            userService.updateProfile(principal.getUsername(), email, fullName, password);
            redirectAttributes.addFlashAttribute("successMessage", "Profile updated successfully.");
        } catch (Exception e) {
            // Kratame to error gia na fanei meta to redirect.
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/profile";
    }
}
