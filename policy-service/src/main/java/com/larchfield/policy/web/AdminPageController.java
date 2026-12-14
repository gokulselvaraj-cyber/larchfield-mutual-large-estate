package com.larchfield.policy.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminPageController {
    @GetMapping("/admin/policies")
    public String page(Model model) {
        model.addAttribute("title", "Policies");
        return "admin/policies";
    }
}
