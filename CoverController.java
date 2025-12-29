package com.springboot.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CoverController {

    @GetMapping("/cover")
    public String cover(HttpSession session) {
        Boolean isLoggedIn = (Boolean) session.getAttribute("login");
        if (isLoggedIn == null || !isLoggedIn) {
            return "redirect:/login";
        }
        return "cover";
    }
}