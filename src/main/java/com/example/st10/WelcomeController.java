package com.example.st10;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class WelcomeController {


    @GetMapping("/index")
    public String welcome(Model model) {
        return "/user/index";
    }

}
