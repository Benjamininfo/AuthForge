package com.auth.authForge.auth.dtos;

import com.auth.authForge.auth.validations.ExistsByUsername;
import jakarta.validation.constraints.NotBlank;

public record UserRegisterDto(
        @NotBlank String name,
        @NotBlank String lastName,
        @ExistsByUsername @NotBlank String username,
        @NotBlank String passwd
){}
