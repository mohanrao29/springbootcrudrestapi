package com.springbootputin.springbootcruddemo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import com.springbootputin.springbootcruddemo.dao.emprepository;
import com.springbootputin.springbootcruddemo.entity.Employee;


@org.springframework.stereotype.Service 
public class Service {
	@Autowired
private emprepository emprepository;
	public Employee createEmployee(Employee employee) {
		Employee emp=null;
 try {
	  emp=	emprepository.save(employee);
} catch (Exception e) {
	e.printStackTrace(); 
}
return emp;
 
 
 
}
public List<Employee>getallemployees(){
	return emprepository.findAll();
	
}
public Optional<Employee> getemployeebyid(Long id) {
	return emprepository.findById(id);	
}
public void update(Employee emp) {
	 emprepository.save(emp);
	 
}
public void delete(Employee emp){
	emprepository.delete(emp);
}
}
