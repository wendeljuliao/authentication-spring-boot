package com.wendel.authentication.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record RegisterRequest(
  @NotBlank(message = "O email não pode ser vazio") @Email String email, 
  @NotBlank(message = "A senha não pode ser vazia") String password, 
  @NotBlank(message = "O nome não pode ser vazio") String name) {
}
