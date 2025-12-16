package com.project.demo.service;

import java.util.List;
import java.util.Optional;

import com.project.demo.entities.Employee;


public interface EmployeeService {
	
	public String save(Employee employee);
	
	public Optional<Employee> findById(int id);
	
	public List<Employee> findAll();
	
	public String deleteById(int id);
	
	public String update(int id,Employee employee);
}
