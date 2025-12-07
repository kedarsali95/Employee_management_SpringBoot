package com.Spring.BOOT_REST.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Spring.BOOT_REST.Entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

	

	

	boolean existsByMobileOrEmail(Long mobile, String email);

	Optional<Employee> findById(Long id);

	List<Employee> findByDepartment(String dept);

	List<Employee> findByEmail(String email);

}
