package com.auth.authForge.project.dtos;

import lombok.Builder;

import java.util.List;

@Builder
public record ProjectListDto (
        Long id,
        String name,
        String description,
        boolean finish,
        String date,
        String username
){}
