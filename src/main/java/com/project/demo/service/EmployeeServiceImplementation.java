package com.project.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.demo.entities.Employee;
import com.project.demo.repository.EmployeeRepository;

@Service
public class EmployeeServiceImplementation implements EmployeeService{
	
	@Autowired
	private EmployeeRepository emp;
	

	@Override
	public String save(Employee employee) {
		 emp.save(employee);
		 return "Added Successfully";
	}

	@Override
	public Optional<Employee> findById(int id) {
		return emp.findById(id);
	}

	@Override
	public List<Employee> findAll() {
		return emp.findAll();
	}

	@Override
	public String deleteById(int id) {
		emp.deleteById(id);
		return "Deletion Successful";
	}

	@Override
	public String update(int id, Employee employee) {
		Employee existing=(Employee) emp.getById(id);
		existing.setName(employee.getName());
		existing.setDepartment(employee.getDepartment());
		existing.setDesignation(employee.getDesignation());
		existing.setJoiningDate(employee.getJoiningDate());
		existing.setSalary(employee.getSalary());
		return "Updation Successful";
		
	}



	
	

		
}
