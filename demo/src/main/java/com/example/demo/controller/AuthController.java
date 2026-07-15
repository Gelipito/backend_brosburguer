package com.example.demo.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.LoginResponse;
import com.example.demo.modelo.User;
import com.example.demo.repository.UserDao;
import com.example.demo.security.JwtService;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private UserDao userDao;

    @Autowired
    private JwtService jwtService;

    @PostMapping("/login")
        public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        Optional<User> user = userDao.findByUsername(request.getUsername());

                if (user.isEmpty()) {
                         return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body("Usuario no encontrado");
                }

                if (!user.get().getPassword().equals(request.getPassword())) {
                        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body("Contraseña incorrecta");
                }

                if (!user.get().getRole().equalsIgnoreCase("ADMIN")) {
                        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body("Solo los administradores pueden acceder a este sistema");
                }

                String token = jwtService.generateToken(user.get().getUsername());

                return ResponseEntity.ok(
                    new LoginResponse(token, user.get().getRole())
                );
        }
}