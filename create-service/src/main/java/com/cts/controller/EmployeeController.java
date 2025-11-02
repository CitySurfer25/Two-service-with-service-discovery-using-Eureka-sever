package com.cts.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cts.entity.Employee;
import com.cts.service.EmployeeService;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
	@Autowired
	private EmployeeService employeeService;
	
	@GetMapping
	public ResponseEntity<List<Employee>> getAll(){
		var employees=employeeService.getAll();
		
		return ResponseEntity.ok(employees);
		
		
	}
	@GetMapping("/{id}")
	public ResponseEntity<Employee> getById(@PathVariable int id){
		
		var employee=employeeService.getById(id);
		return ResponseEntity.ok(employee);
		
	}
	
	@PostMapping
	public ResponseEntity<Employee> save(@RequestBody Employee employee){
		//var emp=employeeService.add(employee);
		
		//return ResponseEntity.status(HttpStatus.CREATED).body(emp);
		
		Employee emp = employeeService.add(employee);
		System.out.println("Saved Employee: " + emp);
		return ResponseEntity.status(HttpStatus.CREATED).body(emp);

		
	}
	

}
