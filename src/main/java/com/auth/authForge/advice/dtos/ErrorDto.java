package com.auth.authForge.advice.dtos;

import lombok.Data;

import java.util.Date;

@Data
public class ErrorDto {
    private String error;
    private String message;
    private int status;
    private Date date;
}
