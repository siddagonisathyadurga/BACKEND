package com.example.salary_bill_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.salary_bill_backend.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
}
