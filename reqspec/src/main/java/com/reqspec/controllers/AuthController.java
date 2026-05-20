package com.reqspec.controllers;

import com.reqspec.services.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @RequestMapping("/login")
    public String showLoginForm(@RequestParam(required = false) String logout,
                                 @RequestParam(required = false) String error,
                                 Model model) {
        // To logout erxetai apo to url meta apo logout.
        if (logout != null) {
            model.addAttribute("logoutMessage", "You have been logged out.");
        }
        // To error to vazei to Spring Security meta apo lathos login.
        if (error != null) {
            model.addAttribute("errorMessage", "Invalid username or password.");
        }
        return "auth/login";
    }

    @RequestMapping("/register")
    public String showRegistrationForm() {
        return "auth/register";
    }

    @RequestMapping("/save")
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
            // An uparxei hdh username h email, gyrname pisw sto register.
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/register";
        }
    }
}
