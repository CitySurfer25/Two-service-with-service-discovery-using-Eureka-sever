package com.cts.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.cts.entity.Employee;
import com.cts.service.EmployeeService;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {
	
	@Autowired
	private EmployeeService employeeService;
	
	@GetMapping("/{id}")
	private ResponseEntity<Employee> getById(@PathVariable int id){
		

		var employee=employeeService.getById(id);
		return ResponseEntity.ok(employee);
		
	}
	@PutMapping("/{id}")
	private ResponseEntity<Employee> updateEmployee(@PathVariable int id, @RequestBody Employee employee){
		var emp = employeeService.updateEmployee(id, employee);
		return new ResponseEntity<Employee>(emp,HttpStatus.CREATED);
		
		
	}
	
	@DeleteMapping("/{id}")
	private ResponseEntity<Void> deleteEmployee(@PathVariable int id)
	{
		
		employeeService.deleteEmployee(id);
		return ResponseEntity.noContent().build();
		
	}

}
