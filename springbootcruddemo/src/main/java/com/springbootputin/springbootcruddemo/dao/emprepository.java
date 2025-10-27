package com.springbootputin.springbootcruddemo.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springbootputin.springbootcruddemo.entity.Employee;

public interface emprepository extends JpaRepository<Employee, Long> {

}
