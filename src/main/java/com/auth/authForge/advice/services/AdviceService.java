package com.auth.authForge.advice.services;

import com.auth.authForge.advice.dtos.ErrorDto;
import org.springframework.http.HttpStatus;

public interface AdviceService {
    ErrorDto buildErrorDto(String error, String message, HttpStatus status);
}
