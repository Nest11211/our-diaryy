package com.springboot.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GiftController {

    @GetMapping("/gift")
    public String gift(HttpSession session) {
        Boolean isLoggedIn = (Boolean) session.getAttribute("login");
        if (isLoggedIn == null || !isLoggedIn) {
            return "redirect:/login";
        }
        return "gift";  // ← ชื่อไฟล์ต้องตรงกับ gift.jsp
    }
}