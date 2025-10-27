package com.springbootputin.springbootcruddemo.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springbootputin.springbootcruddemo.entity.Employee;
import com.springbootputin.springbootcruddemo.service.Service;

import jakarta.validation.Valid;

@RestController
@RequestMapping(value ="/display")
public class Homecontroller {
	@Autowired
public Service service;	 
@PostMapping(value ="/kkr")	 
public ResponseEntity<?> createEmployee(@Valid @RequestBody Employee employee, BindingResult bindingResult) {
    if (bindingResult.hasErrors()) {
        Map<String, String> errors = new HashMap<>();
        for (FieldError error : bindingResult.getFieldErrors()) {
            errors.put(error.getField(), error.getDefaultMessage());
            
        }
        return ResponseEntity.badRequest().body(errors);
    } else {
    	Employee emp=service.createEmployee(employee);
    	if(emp!=null) {
    		 return new ResponseEntity<Employee>(employee,HttpStatus.CREATED);

    	}else {
    		return ResponseEntity.badRequest().body("failed");
    	}
           }
}
@GetMapping(value ="/getall")
public List<Employee>getallemployees(){
	return service.getallemployees();
	
}
@GetMapping(value ="/getall/{id}")
public Optional<Employee> getemployeebyid(@PathVariable Long id) {
	return service.getemployeebyid(id);	
}
@PutMapping(value ="/up/{id}")
public void update(@RequestBody Employee emp) {
	service.update(emp);
}
@DeleteMapping(value ="/deletedr/{id}")
public void delete(@RequestBody Employee emp) {
	service.delete(emp);
}

}
