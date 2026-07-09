package com.jonathan.security_jwt.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthRequest {
    private  String nombre;
    private String email;
    private String password;
    private String rol;
}
