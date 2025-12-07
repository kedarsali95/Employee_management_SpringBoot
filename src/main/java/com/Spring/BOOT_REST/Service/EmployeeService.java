package com.Spring.BOOT_REST.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Spring.BOOT_REST.Entity.Employee;
import com.Spring.BOOT_REST.Repository.EmployeeRepository;
import com.Spring.BOOT_REST.dto.ResponseDto;
import com.Spring.BOOT_REST.exception.DataExistsException;
import com.Spring.BOOT_REST.exception.DataNotFoundException;

@Service
public class EmployeeService {
		@Autowired
		EmployeeRepository repository;
		
		public ResponseDto save( Employee employee)
		{
			if(repository.existsByMobileOrEmail(employee.getMobile(),employee.getEmail()))
				throw new DataExistsException("Email or Mobile Already exists");
				  repository.save(employee);
				  return new ResponseDto("data Added success",employee);
		}
		
		
		public ResponseDto fetchAll()
	    {
	    	List<Employee> employees = repository.findAll();
	    	if(employees.isEmpty())
	    		throw new DataNotFoundException(" NO data present");
	    	else 
	    		return new ResponseDto("Data Found",employees);
	    	
	    }
		
		public ResponseDto findById(Long id)
		{
			Employee employees =repository.findById(id).orElseThrow(()-> new DataNotFoundException("No Record found with Id:"+id));
			return new ResponseDto("data found by id",employees);
		}
		


		public ResponseDto fetchByDept(String dept) {
			List<Employee> employees  = repository.findByDepartment(dept);
			if(employees.isEmpty())
				throw new DataNotFoundException("No Data present with Department:"+dept);
			else 
				return new ResponseDto("Data Found",employees);
			
		}


		public ResponseDto fetchByEmail(String email)
		{
			List<Employee> employees  = repository.findByEmail(email);
			if(employees.isEmpty())
			throw new DataNotFoundException("No Data present with Department:"+email);
		else 
			return new ResponseDto("Data Found",employees);
		
		}
		
		public void deleteById(Integer id)
		{
			repository.findById(id).orElseThrow(()-> new DataNotFoundException("No Record found with Id:"+id));
			repository.deleteById(id);
		
		}
		
		public ResponseDto updateCompletly(Integer id, Employee employee)
		{
			
			repository.findById(id).orElseThrow(()-> new DataNotFoundException("No Record found with Id:"+id));
			employee.setId(id);
			repository.save(employee);
			return new ResponseDto("Data Updated Success",employee);
			
		}
		
		public ResponseDto updatePartially(Integer id, Employee employee)
		{
			Employee exEmployee = repository.findById(id).orElseThrow(()-> new DataNotFoundException("No Record found with Id:"+id));
			exEmployee.setDepartment(employee.getDepartment()==null ? exEmployee.getDepartment():employee.getDepartment());
			exEmployee.setEmail(employee.getEmail()==null ? exEmployee.getEmail():employee.getEmail());	
			exEmployee.setName(employee.getName()==null ? exEmployee.getName():employee.getName());	
			exEmployee.setSalary(employee.getSalary()==null ? exEmployee.getSalary():employee.getSalary());
			repository.save(exEmployee);
			return new ResponseDto("DATA Updated Successs",exEmployee);	
		}
	}
