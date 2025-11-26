package com.auth.authForge.advice.services;

import com.auth.authForge.advice.dtos.ErrorDto;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class AdviceServiceImpl implements AdviceService {


    @Override
    public ErrorDto buildErrorDto(String error, String message, HttpStatus status) {
        ErrorDto errorDto = new ErrorDto();
        errorDto.setError(error);
        errorDto.setMessage(message);
        errorDto.setStatus(status.value());
        errorDto.setDate(new Date());
        return errorDto;
    }
}
