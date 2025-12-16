package com.project.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.demo.entities.Employee;





public interface EmployeeRepository extends JpaRepository<Employee,Integer>{
	
	//all crud methods
	
	List<Employee>getByDepartment(String department);
	
	List<Employee>getBySalaryGreaterThan(double Salary);

}
