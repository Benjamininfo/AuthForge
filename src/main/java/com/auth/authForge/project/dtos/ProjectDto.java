package com.auth.authForge.project.dtos;

import lombok.Builder;

import java.util.List;

@Builder
public record ProjectDto(
        String name,
        String description,
        List<String> todos,
        boolean finish,
        String date,
        String username
) {}
