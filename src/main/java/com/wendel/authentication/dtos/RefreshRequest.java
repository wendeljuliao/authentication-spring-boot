package com.wendel.authentication.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RefreshRequest(@NotNull @NotBlank String refreshToken) {

}
