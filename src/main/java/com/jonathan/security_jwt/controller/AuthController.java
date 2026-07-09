package com.jonathan.security_jwt.controller;

import com.jonathan.security_jwt.model.AuthRequest;
import com.jonathan.security_jwt.model.AuthResponse;
import com.jonathan.security_jwt.model.Usuario;
import com.jonathan.security_jwt.repository.UsuarioRepository;
import com.jonathan.security_jwt.segurity.JwtService;
import com.jonathan.security_jwt.service.UsuarioSevice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtService jwtService;
    @Autowired
    private UsuarioSevice usuarioSevice;

    @PostMapping("/registro")
    public ResponseEntity<String> registro (@RequestBody AuthRequest request){
        Usuario usuario = new Usuario();
        usuario.setNombre(request.getNombre());
        usuario.setEmail(request.getEmail());
        usuario.setPassword(passwordEncoder.encode(request.getPassword()));
        usuario.setRol(request.getRol());
        usuarioRepository.save(usuario);
        return ResponseEntity.ok("Usuario registrado con exito.");
    }



    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request){
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(), request.getPassword()
                )
        );
        UserDetails userDetails = usuarioSevice.loadUserByUsername(request.getEmail());
        String token = jwtService.generarToken(userDetails);
        Usuario usuario = usuarioRepository.findByEmail(request.getEmail()).get();
        return ResponseEntity.ok(new AuthResponse(token, usuario.getEmail(), usuario.getRol()));
    }
}
