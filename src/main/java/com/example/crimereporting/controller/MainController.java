package com.example.crimereporting.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    @GetMapping("/")
    public String homePage() {
        return "index";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }

    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }

    @GetMapping("/default")
    public String defaultAfterLogin(Authentication authentication) {

        if (authentication != null && authentication.getAuthorities() != null) {
            // Role list me loop lagao instead of just first() (safe for multiple roles)
            boolean isOfficer = authentication.getAuthorities()
                    .stream()
                    .anyMatch(auth -> auth.getAuthority().equals("ROLE_OFFICER"));

            boolean isUser = authentication.getAuthorities()
                    .stream()
                    .anyMatch(auth -> auth.getAuthority().equals("ROLE_USER"));

            if (isOfficer) {
                return "redirect:/officer/dashboard";
            } else if (isUser) {
                return "redirect:/user/dashboard";
            }
        }

        return "redirect:/login?error";
    }
}
