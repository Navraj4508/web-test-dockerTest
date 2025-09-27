package com.web.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.web.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
