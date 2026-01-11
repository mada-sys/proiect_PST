package org.example.controller;

import org.example.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller; // IMPORTANT: Fără "Rest"
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {

    @Autowired
    private ProductService productService;

    @GetMapping("/") // Aceasta este ruta principală
    public String viewHomePage(Model model) {
        model.addAttribute("products", productService.findAll());
        return "index"; // Trebuie să fie exact numele fișierului html, fără .html
    }
}