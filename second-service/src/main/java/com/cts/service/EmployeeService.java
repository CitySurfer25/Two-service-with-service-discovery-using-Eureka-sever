package com.cts.service;

import com.cts.entity.Employee;

public interface EmployeeService {
	Employee getById(int id);
	
	Employee updateEmployee(int id, Employee employee);
	void deleteEmployee(int id);
	

}
