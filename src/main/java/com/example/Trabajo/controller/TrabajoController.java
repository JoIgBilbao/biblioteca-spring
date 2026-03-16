package com.example.Trabajo.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController

public class TrabajoController {
    @GetMapping("/hola")
    public String Trabajo() {
        return "hola mundo";
    }
    
}
