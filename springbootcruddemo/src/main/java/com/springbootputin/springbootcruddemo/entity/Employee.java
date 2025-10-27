package com.springbootputin.springbootcruddemo.entity;

 

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
 
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table
public class Employee {
	@Id
	@GeneratedValue(strategy =GenerationType.AUTO)
private long id;
@NotEmpty
@NotNull
@NotBlank(message="name is mandatory")
@Size(min =5,max =10)
@Column(unique =true)
private String name;
private String address;
public Employee(long id, String name, String address) {
	super();
	this.id = id;
	this.name = name;
	this.address = address;
}
public long getId() {
	return id;
}
public void setId(long id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getAddress() {
	return address;
}
public void setAddress(String address) {
	this.address = address;
}
public Employee() {
	super();
}
@Override
public String toString() {
	return "Employee [id=" + id + ", name=" + name + ", address=" + address + "]";
}

}
