package com.EMS.controller;



import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.EMS.Service.EmployeeService;
import com.EMS.entity.Employee;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/employees")
public class EmplopyeeController 
{
  
	private EmployeeService employeeService;

	public EmplopyeeController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}
	
	@PostMapping
	public String createEmployee(@Valid @RequestBody Employee employee) {
		return employeeService.createEmployee(employee);
	}
	
	@GetMapping("/get/{email}")
	public Object fetchEmployeeById(@PathVariable String email) {
		return employeeService.fetchEmployeeById(email);
	}
	
	@GetMapping("/getAll")
	public Object fetchAllEmployee() {
		return employeeService.fetchAllEmployee();
	}
	
	@DeleteMapping("/delete/{email}")
	public String deleteEmployeeById(@PathVariable String email) {
		return employeeService.deleteEmployeeById(email);
		 
		
	}
	
	@PutMapping("/update/{email}")
	public String updateEmployeeById(@PathVariable String email, @RequestBody Employee employee) {
		return employeeService.updateEmployeeById(email, employee);
	}

	
	
}
