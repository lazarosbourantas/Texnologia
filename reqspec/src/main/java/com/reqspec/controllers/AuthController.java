package com.reqspec.controllers;

import com.reqspec.services.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Handles user authentication: login and registration views and form submissions.
 */
@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/login")
    public String showLoginForm(@RequestParam(required = false) String logout,
                                 @RequestParam(required = false) String error,
                                 Model model) {
        if (logout != null) {
            model.addAttribute("logoutMessage", "You have been logged out.");
        }
        if (error != null) {
            model.addAttribute("errorMessage", "Invalid username or password.");
        }
        return "auth/login";
    }

    @GetMapping("/register")
    public String showRegistrationForm() {
        return "auth/register";
    }

    @PostMapping("/register")
    public String processRegistration(@RequestParam String username,
                                       @RequestParam String password,
                                       @RequestParam String email,
                                       @RequestParam String fullName,
                                       RedirectAttributes redirectAttributes) {
        try {
            userService.registerUser(username, password, email, fullName);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Account created! Please log in.");
            return "redirect:/login";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/register";
        }
    }
}
