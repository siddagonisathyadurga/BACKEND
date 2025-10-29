package com.example.salary_bill_backend.model; // This MUST match your folder path

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "EMPLOYEE")
public class Employee {
    @Id
    private int personNo;
    private String name;
    private double salary;
    private double medical;
    private double insurance;

    // Default Constructor (required by JPA)
    public Employee() {}

    // Getters and Setters (REQUIRED for JSON output)
    public int getPersonNo() { return personNo; }
    public void setPersonNo(int personNo) { this.personNo = personNo; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    public double getMedical() { return medical; }
    public void setMedical(double medical) { this.medical = medical; }
    public double getInsurance() { return insurance; }
    public void setInsurance(double insurance) { this.insurance = insurance; }
}