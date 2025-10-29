package com.example.salary_bill_backend.repository;

import com.example.salary_bill_backend.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    // This file acts as the bridge between your Java code and the Oracle database.
    // Spring Data JPA automatically provides methods like findAll(), save(), etc.
}