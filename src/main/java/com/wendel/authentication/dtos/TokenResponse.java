package com.wendel.authentication.dtos;

import java.util.List;

public record TokenResponse(
    String accessToken,
    String refreshToken,
    String type,
    String email,
    String name,
    List<String> roles) {

}
