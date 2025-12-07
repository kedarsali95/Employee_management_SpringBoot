package com.Spring.BOOT_REST.exception;


import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class DataExistsException extends RuntimeException{
	private String message;

}
