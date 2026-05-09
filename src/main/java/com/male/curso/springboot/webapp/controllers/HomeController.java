package com.male.curso.springboot.webapp.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class HomeController {

    @GetMapping({"","/", "/home"})
    public String home() {

        //redireccioona al comtemido de otro comtrolador
        return "redirect:/list";
        //return "forward:/list";  ---Hace lo mismo pero no recarga ni cambia parametros
        
    }
    
}
