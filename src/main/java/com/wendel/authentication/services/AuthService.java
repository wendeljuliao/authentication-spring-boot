package com.wendel.authentication.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.wendel.authentication.dtos.LoginRequest;
import com.wendel.authentication.dtos.RefreshRequest;
import com.wendel.authentication.dtos.RegisterRequest;
import com.wendel.authentication.dtos.TokenResponse;
import com.wendel.authentication.entities.RefreshToken;
import com.wendel.authentication.entities.User;

@Service
public class AuthService {

  @Autowired
  private AuthenticationManager authManager;
  @Autowired
  private UserService userService;
  @Autowired
  private JwtService jwtService;
  @Autowired
  private RefreshTokenService refreshTokenService;

  public TokenResponse login(LoginRequest body) {
    try {
      Authentication auth = authManager.authenticate(
          new UsernamePasswordAuthenticationToken(
              body.email(),
              body.password()));

      User user = (User) auth.getPrincipal();

      String accessToken = jwtService.generateToken(user);

      RefreshToken refreshToken = refreshTokenService.createRefreshToken(user);

      return new TokenResponse(
          accessToken,
          refreshToken.getToken(),
          "Bearer",
          user.getEmail(),
          user.getName(),
          user.getAuthorities().stream()
              .map(a -> a.getAuthority())
              .toList());
    } catch (BadCredentialsException | UsernameNotFoundException ex) {
      throw new ResponseStatusException(
          HttpStatus.UNAUTHORIZED,
          "Email ou senha inválidos");
    }
  }

  public void register(RegisterRequest body) {
    userService.register(body);
  }

  public TokenResponse refreshToken(RefreshRequest request) {
    return refreshTokenService.refresh(request);
  }

}
