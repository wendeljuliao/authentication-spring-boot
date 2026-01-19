package com.wendel.authentication.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.wendel.authentication.dtos.LoginRequest;
import com.wendel.authentication.dtos.RegisterRequest;
import com.wendel.authentication.entities.User;
import com.wendel.authentication.repositories.UserRepository;

@Service
public class UserService implements UserDetailsService {

  @Autowired
  private UserRepository userRepository;
  @Autowired
  private PasswordEncoder encoder;

  @Override
  public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
    return userRepository.findByEmail(email)
        .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));
  }

  public void register(RegisterRequest body) {
    Optional<User> userOptinal = userRepository.findByEmail(body.email());

    if (userOptinal.isPresent()) {
      throw new RuntimeException("Usuário já existe");
    }
    User user = new User();
    user.setEmail(body.email());
    user.setName(body.name());
    user.setPassword(encoder.encode(body.password()));

    userRepository.save(user);
  }

}
