package com.example.st10.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@org.springframework.stereotype.Controller
public class Controller {
    @GetMapping("/cv")
    public String cv(Model model) {
        return "user/cv";
    }
}
