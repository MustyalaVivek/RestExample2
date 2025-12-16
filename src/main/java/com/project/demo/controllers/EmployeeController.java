


package com.project.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.demo.entities.Employee;
import com.project.demo.repository.EmployeeRepository;
import com.project.demo.service.EmployeeService;

@RestController
@RequestMapping("/api")
public class EmployeeController {
	@Autowired
	private EmployeeRepository emp;
	@Autowired
	private EmployeeService empservice;
	
	@PostMapping("/Employees")
	public String addEmployees(@RequestBody Employee employee) {
		emp.save(employee);
		return "Added Successfully";
	}
	
	@GetMapping("/Employees")
	public List<Employee> getEmployees() {
		return emp.findAll();
	}
	
	@GetMapping("/Employees/{id}")
	public List<Employee> getEmployees(@PathVariable int id) {
		return emp.findAll();
	}
	
	@DeleteMapping("/Employees/{id}")
	public String deleteEmployees(@PathVariable int id) {
		 emp.deleteById(id);
		 return "Deletion Successful";
	}
	
	@PutMapping("/Employees/id/{id}")
	public String UpdateEmployees(@PathVariable int id , @RequestBody Employee employee ) {
		 empservice.update(id, employee);
		 return "Updation Successful";
	}
	
	@GetMapping("/Employees/department/{department}")
	
	public List<Employee> getByDept(@PathVariable String department){
		return emp.getByDepartment(department);
	}
	
@GetMapping("/Employees/salary/{salary}")
	
	public List<Employee> getByDept(@PathVariable Double salary){
		return emp.getBySalaryGreaterThan(salary);
	}
}
