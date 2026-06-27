package com.ai.interviewpartner.controller;

import com.ai.interviewpartner.web.SessionKeys;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String index(HttpSession session) {
        if (session != null && session.getAttribute(SessionKeys.USER_ID) != null) {
            return "redirect:/home.html";
        }
        return "redirect:/login.html";
    }
}
