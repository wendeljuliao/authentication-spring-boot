package com.wendel.authentication.services;

import java.time.Instant;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.wendel.authentication.dtos.RefreshRequest;
import com.wendel.authentication.dtos.TokenResponse;
import com.wendel.authentication.entities.RefreshToken;
import com.wendel.authentication.entities.User;
import com.wendel.authentication.repositories.RefreshTokenRepository;

@Service
public class RefreshTokenService {

  @Value("${jwt.refresh.expiration}")
  private Long refreshExpiration;
  @Autowired
  private RefreshTokenRepository repository;
  @Autowired
  private JwtService jwtService;

  public RefreshToken createRefreshToken(User user) {

    RefreshToken refreshToken = new RefreshToken();
    refreshToken.setUser(user);
    refreshToken.setToken(UUID.randomUUID().toString());
    refreshToken.setExpiryDate(
        Instant.now().plusMillis(refreshExpiration));

    return repository.save(refreshToken);
  }

  public RefreshToken verifyExpiration(RefreshToken token) {

    if (token.getExpiryDate().isBefore(Instant.now())) {
      repository.delete(token);
      throw new RuntimeException("Refresh token expirado");
    }

    return token;
  }

  public TokenResponse refresh(RefreshRequest request) {
    RefreshToken refreshToken = repository
        .findByToken(request.refreshToken())
        .map(this::verifyExpiration)
        .orElseThrow(() -> new RuntimeException("Refresh token inválido"));

    User user = refreshToken.getUser();
    String newAccessToken = jwtService.generateToken(user);

    return new TokenResponse(
        newAccessToken,
        refreshToken.getToken(),
        "Bearer",
        user.getEmail(),
        user.getName(),
        user.getAuthorities().stream()
            .map(a -> a.getAuthority())
            .toList());
  }

}
