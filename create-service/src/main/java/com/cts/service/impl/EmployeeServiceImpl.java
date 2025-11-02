package com.cts.service.impl;

import java.util.List;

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
	public List<Employee> getAll() {
		// TODO Auto-generated method stub
		return employeeRepository.findAll();
	}

	@Override
	public Employee getById(int id) {
		
		return employeeRepository.findById(id).orElseThrow(()-> new EmployeeNotFoundError("Employee not found with this id "+id));
	}

	@Override
	public Employee add(Employee employee) {
		// TODO Auto-generated method stub
		return employeeRepository.save(employee);
	}

}
