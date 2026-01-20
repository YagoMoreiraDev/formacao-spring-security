package com.example.tutorial_spring_security;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @GetMapping("/api/message")
    public ResponseEntity<String> getMessage() {
        return ResponseEntity.ok("Testando acesso com e sem autenticação");
    }

    @GetMapping("/api/admin")
    public ResponseEntity<String> getMesageAdmin() {
        return ResponseEntity.ok("Acesso Administrador Realizado");
    }

    @GetMapping("/api/regular")
    public ResponseEntity<String> getMesageRegular() {
        return ResponseEntity.ok("Acesso somente para quem está autenticado");
    }
}
