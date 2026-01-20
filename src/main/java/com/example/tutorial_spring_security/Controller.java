package com.example.tutorial_spring_security;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @GetMapping("/api/mesage")
    public ResponseEntity<String> getMesage() {
        return ResponseEntity.ok("Testando acesso com e sem autenticação");
    }
}
