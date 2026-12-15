package com.flm.controller;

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

import com.flm.model.Employee;
import com.flm.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
	@Autowired
	EmployeeService service;

	@GetMapping
	public String sayHello() {

		return "Hey Hello from Employee Controller";
	}

	@PostMapping("/add")
	public String insertEmployee(@RequestBody Employee employee) {
		return service.addEmployee(employee);
	}

	@PutMapping("/updated")
	public String mergeEmployee(@RequestBody Employee employee) {
		return service.updateEmployee(employee);
	}

	@DeleteMapping("/delete/{eid}")
	public String deleteEmployee(@PathVariable("eid") int empId) {
		return service.deleteEmployee(empId);
	}

	@GetMapping("/getEmployee/{eid}")
	public Employee getEmployee(@PathVariable("eid") int empId) {
		return service.getEmployee(empId);
	}

	@GetMapping("/fetchAll")
	public List<Employee> getAll() {

		return service.getAllEmployee();
	}

	@GetMapping("/fetchAllBetween/{sal1}/{sal2}")
	public List<Employee> getAllBetween(@PathVariable("sal1") int sal1, @PathVariable("sal2") int sal2) {
		return service.getAllEmployeesBetween(sal1, sal2);
	}

	@GetMapping("/fetchAllByDesg/{desg}")
	public List<Employee> getAllByDesg(@PathVariable("desg") String desg) {
		return service.getAllEmployeesByDesg(desg);
	}

}
