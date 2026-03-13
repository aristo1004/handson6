package com.aris.handson6.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class AboutController {

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("appName", "Spring MVC Lab");
        model.addAttribute("version", "1.0");
        model.addAttribute("author", "Aris Gans");
        model.addAttribute("technologies",
                List.of("Jayapura, 31 Desember 2007", "Jayapura, Indonesia", "Arisgans1231@gmail.com", "082152845534", "Teknik informatika", "Olahraga"));
        return "about";
    }
}
