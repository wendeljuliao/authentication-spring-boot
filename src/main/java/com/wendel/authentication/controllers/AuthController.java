package com.wendel.authentication.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.wendel.authentication.dtos.LoginRequest;
import com.wendel.authentication.dtos.RefreshRequest;
import com.wendel.authentication.dtos.RegisterRequest;
import com.wendel.authentication.dtos.TokenResponse;
import com.wendel.authentication.entities.RefreshToken;
import com.wendel.authentication.entities.User;
import com.wendel.authentication.services.AuthService;
import com.wendel.authentication.services.UserService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/auth")
public class AuthController {

  @Autowired
  private AuthService authService;

  @PostMapping("/login")
  public ResponseEntity<TokenResponse> login(@Valid @RequestBody LoginRequest body) {
    return ResponseEntity.ok(authService.login(body));
  }

  @PostMapping("/register")
  public ResponseEntity<String> register(@Valid @RequestBody RegisterRequest body) {
    authService.register(body);
    return ResponseEntity.status(HttpStatus.CREATED).body("Usuário criado.");
  }

  @PostMapping("/refresh")
  public ResponseEntity<TokenResponse> refresh(@Valid @RequestBody RefreshRequest request) {
    return ResponseEntity.status(HttpStatus.CREATED).body(authService.refreshToken(request));
  }

  @PostMapping("/logout")
  public ResponseEntity<TokenResponse> logout(@Valid @RequestBody RefreshRequest request) {
    return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
  }
}