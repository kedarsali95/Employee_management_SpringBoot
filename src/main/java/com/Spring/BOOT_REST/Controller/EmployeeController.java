package com.Spring.BOOT_REST.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.Spring.BOOT_REST.Entity.Employee;
import com.Spring.BOOT_REST.Repository.EmployeeRepository;
import com.Spring.BOOT_REST.Service.EmployeeService;
import com.Spring.BOOT_REST.dto.ResponseDto;
import com.Spring.BOOT_REST.exception.DataExistsException;

import io.swagger.v3.oas.annotations.Operation;


@RestController
@RequestMapping("/api/v1")
public class EmployeeController {
	
	@Autowired
	EmployeeRepository repository;
	
		@Autowired
		EmployeeService service;
		
		@PostMapping("/Employee")
		@ResponseStatus(value=HttpStatus.CREATED)
		@Operation(summary="Save a Record")
		public ResponseDto save(@RequestBody Employee employee)
		{
			return service.save(employee);
			  	  
		} 
	    @GetMapping("/employee")
	    @Operation(summary="fetch Records")
	    @ResponseStatus(value=HttpStatus.OK)
	    public ResponseDto fetchAll()
	    {
	    	
	    		return service.fetchAll();
	    	
	    }
	    @GetMapping("/employee/{id}")
	    
	    @Operation(summary="fetch records By id")
	    public ResponseDto findById(@PathVariable Long id)
	    {
	    	return service.findById(id);
	    }
	    
	    @GetMapping("/employee/department/{dept}")
	    @Operation(summary="fetch records By Department")
	    public ResponseDto fetchByDept(@PathVariable String dept)
	    {
	    	return service.fetchByDept(dept);
	    }
	    
	    @GetMapping("/employee/email/{email}")
	    @Operation(summary="fetch records By Email")
	    public ResponseDto fetchByEmail(@PathVariable String email)
	    {
			return service.fetchByEmail(email);
	    	
	    }
	    
	    @DeleteMapping("/delete/{id}")
	    @Operation(summary="Delete records")
	    @ResponseStatus(value=HttpStatus.NO_CONTENT)
	    public void deleteEmployee(@PathVariable Integer id) {
	        service.deleteById(id);
	    }
	    
	    @PutMapping("/employee/{id}")
	    @Operation(summary="Update Record Completly")
	    @ResponseStatus(value=HttpStatus.OK)
	    public ResponseDto updateComplete(@PathVariable Integer id,@RequestBody Employee employee)
	    {
			return service.updateCompletly(id,employee);
	    	
	    }
	    @PatchMapping("/employee/{id}")
	    @Operation(summary="update record partially")
	    @ResponseStatus(value=HttpStatus.OK)
	    public ResponseDto updatePartially(@PathVariable Integer id,@RequestBody Employee employee)
	    {
			return service.updateCompletly(id, employee);
	    	
	    }
	    
}
