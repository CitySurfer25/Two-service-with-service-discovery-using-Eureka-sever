package com.cts.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cts.entity.Employee;
import com.cts.exception.EmployeeNotFoundError;
import com.cts.repository.EmployeeRepository;
import com.cts.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	@Autowired
	private EmployeeRepository employeeRepository;

	@Override
	public Employee getById(int id) {
		// TODO Auto-generated method stub
		return employeeRepository.findById(id).orElseThrow(()-> new EmployeeNotFoundError("Employee not found with this id "+id));
	}

	@Override
	public Employee updateEmployee(int id, Employee employee) {
		// TODO Auto-generated method stub
		if(!employeeRepository.existsById(id)) {
			throw new EmployeeNotFoundError("Employee not found");
		}
		
		return employeeRepository.save(employee);
		
	}

	@Override
	public void deleteEmployee(int id) {
		// TODO Auto-generated method stub
		
		
		employeeRepository.deleteById(id);

	}

}
