package com.Spring.BOOT_REST;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;

@SpringBootApplication
@OpenAPIDefinition(info=@Info(title="Employee Managment REST API", version = "0.0.1",description=" A rest api which perform operation with employee records",contact=@Contact(name="Kedarswami5475@gmail.com")))
public class BootRestApplication {

	public static void main(String[] args) {
		SpringApplication.run(BootRestApplication.class, args);
	}

}
