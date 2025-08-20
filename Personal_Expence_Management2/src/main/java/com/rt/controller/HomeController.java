package com.rt.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/home")
    public String loginPage() {
        return "index"; // This will return index.jsp from /WEB-INF/views/
    }

    @GetMapping("/addExpence")
    public String addExpence() {
        return "addExpence"; // This will return addExpence.jsp from /WEB-INF/views/
    }
}
