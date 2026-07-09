package com.jonathan.security_jwt.controller;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TestController {

    @GetMapping("/privado")
    public ResponseEntity<String> privado(){
       return ResponseEntity.ok("¡Acceso concedido! El token es valido");
    }

    @GetMapping("/publico")
    public ResponseEntity<String> publico(){
        return ResponseEntity.ok("Este endpoint es público, no necesita token");
    }

    @GetMapping("/admin/panel")
    public ResponseEntity<String> adminPanel(){
        return  ResponseEntity.ok("Bienvennido al panel ADMIN");
    }
    @GetMapping("/user/perfil")
    public ResponseEntity<String> userPerfil(){
        return ResponseEntity.ok("Bienvenido a su perfil USER");
    }
}
