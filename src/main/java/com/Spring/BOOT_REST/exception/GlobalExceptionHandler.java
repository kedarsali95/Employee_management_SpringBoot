package com.Spring.BOOT_REST.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.Spring.BOOT_REST.dto.ErrorDto;

@RestControllerAdvice
public class GlobalExceptionHandler {
@ExceptionHandler(DataExistsException.class)
@ResponseStatus(value=HttpStatus.CONFLICT)
public ErrorDto handler(DataExistsException exception) {
	return new ErrorDto(exception.getMessage());
}
}
