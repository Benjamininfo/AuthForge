package com.auth.authForge.auth.dtos;

import jakarta.validation.constraints.NotBlank;

public record UserUpdatePassDto(
        @NotBlank String passwd,
        @NotBlank String confirmPasswd
) {}
