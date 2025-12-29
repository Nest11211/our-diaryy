package com.springboot.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {

    private final String USERNAME = "NestNamkming"; // ✔ แก้ตรงนี้
    private final String PASSWORD = "010166";

    @GetMapping("/")
    public String index() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String loginPage(HttpSession session) {
        Boolean isLoggedIn = (Boolean) session.getAttribute("login");
        if (isLoggedIn != null && isLoggedIn) {
            return "redirect:/cover";
        }
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(
            @RequestParam String username,
            @RequestParam String password,
            HttpSession session,
            Model model
    ) {
        if (USERNAME.equals(username) && PASSWORD.equals(password)) {
            session.setAttribute("login", true);
            session.setAttribute("username", username);
            return "redirect:/cover";
        }

        model.addAttribute("error", "รหัสนี้ไม่ใช่ของเรานะ 🤍");
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
