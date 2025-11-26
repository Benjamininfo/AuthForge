package com.auth.authForge.advice.controllers;

import com.auth.authForge.advice.services.AdviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class HandlerException {

    @Autowired
    private AdviceService adviceService;

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<?> HttpMessageNotReadableException(HttpMessageNotReadableException ex){
        return ResponseEntity.badRequest()
                .body(adviceService.buildErrorDto(
                        "El cuerpo de la peticion no tiene el formato correcto",
                        ex.getMessage(),
                        HttpStatus.BAD_REQUEST));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidation(MethodArgumentNotValidException ex) {
        List<Map<String, String>> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(err -> {
                    assert err.getDefaultMessage() != null;
                    return Map.of(
                            "field", err.getField(),
                            "message", err.getDefaultMessage()
                    );
                })
                .toList();

        return ResponseEntity.badRequest().body(
                adviceService.buildErrorDto("Validation failed", String.valueOf(errors), HttpStatus.BAD_REQUEST)
        );
    }


    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<?> handlerNullPointer(NullPointerException ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(adviceService.buildErrorDto(
                        "Elemento no encontrado o no existe",
                        ex.getMessage(),
                        HttpStatus.NOT_FOUND));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<?> handlerIllegalArgument(IllegalArgumentException ex){
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(adviceService.buildErrorDto(
                        "La petición contiene un elemento No esperado",
                        ex.getMessage(),
                        HttpStatus.INTERNAL_SERVER_ERROR));
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<?> handlerDataIntegrityViolation(DataIntegrityViolationException ex){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(adviceService.buildErrorDto(
                        "La petición un elemento duplicado o existente en la base de datos",
                        ex.getMessage(),
                        HttpStatus.BAD_REQUEST));
    }
    @ExceptionHandler(org.springframework.security.access.AccessDeniedException.class)
    public ResponseEntity<?> handleAccessDenied() {
        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(adviceService.buildErrorDto(
                        "No tienes permisos para acceder a este recurso",
                        "FORBIDDEN",
                        HttpStatus.FORBIDDEN));
    }

    @ExceptionHandler(org.springframework.security.authentication.BadCredentialsException.class)
    public ResponseEntity<?> badCredentials() {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(adviceService.buildErrorDto(
                        "Credenciales incorrectas",
                        "UNAUTHORIZED",
                        HttpStatus.UNAUTHORIZED));
    }

}
