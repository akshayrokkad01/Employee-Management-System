package com.EMS.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.EMS.entity.Employee;
import com.EMS.repository.EmployeeRepository;

@Service
public class EmployeeService {

	private EmployeeRepository employeeRepository;

	public EmployeeService(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}

	// Save
	public String createEmployee(Employee employee) {
		employeeRepository.save(employee);
		return "Data inserted";
	}

	// Fetch byId
	public Object fetchEmployeeById(String email) {
		Optional<Employee> oe = employeeRepository.findById(email);
		// Employee e=oe.get();
		if (oe.isPresent()) {
			return oe.get();
		} else {
			return "Data Not Found";
		}

	}

	// Fetch All
	public Object fetchAllEmployee() {
		List<Employee> li = employeeRepository.findAll();
		if (li.isEmpty()) {
			return "No Data Found";
		} else {
			return li;
		}
	}

	// delete By ID
	public String deleteEmployeeById(String email) {
		Optional<Employee> oe = employeeRepository.findById(email);
		if (oe.isPresent()) {
			employeeRepository.deleteById(email);
			return "Data Deleted";
		} else {
			return "No Data Found";
		}
	}

	// UpdateById

	public String updateEmployeeById(String email, Employee employee) {
		Optional<Employee> oe = employeeRepository.findById(email);
		if (oe.isPresent()) {
			Employee e = oe.get();
			e.setName(employee.getName());
			e.setSalary(employee.getSalary());
			e.setDepartment(employee.getDepartment());
			employeeRepository.save(e);
			return "Data Updated Successfully";

		}
		return "Employee Not Found";
	}

}
