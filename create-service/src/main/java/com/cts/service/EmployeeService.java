package com.cts.service;

import java.util.List;

import com.cts.entity.Employee;

public interface EmployeeService {
	List<Employee> getAll();
	
	Employee getById(int id);
	
	Employee add(Employee employee);

}
