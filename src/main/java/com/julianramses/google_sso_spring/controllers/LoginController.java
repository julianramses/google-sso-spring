package com.julianramses.google_sso_spring.controllers;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;

import org.springframework.web.bind.annotation.GetMapping;

public class LoginController {
    @GetMapping("/home")
    public String home(@AuthenticationPrincipal OAuth2User main){

        String nombre = main.getAttribute("name");
        String email = main.getAttribute("email");

        return "Bienvenido, " + nombre + " ("+ email + ")";
    }
}
