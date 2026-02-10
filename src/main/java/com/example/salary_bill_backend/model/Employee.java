package com.example.salary_bill_backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

@Entity
@Table(name = "EMPLOYEE")
public class Employee {

    @Id
    @Column(name = "PERSON_NO")
    private int personNo;

    @Column(name = "NAME")
    private String name;

    @Column(name = "SALARY")
    private double salary;

    @Column(name = "MEDICAL")
    private double medical;

    @Column(name = "INSURANCE")
    private double insurance;

    // --- NEW COLUMNS FOR ITAX ---
    @Column(name = "ITAX_PERCENT")
    private double itaxPercent;

    @Column(name = "NET_AMOUNT")
    private double netAmount;
    // ----------------------------

    @Column(name = "BILL_NO")
    private String billNo;

    @Column(name = "BILL_DATE")
    private String billDate;

    @Column(name = "DV_NO")
    private String dvNo;

    @Column(name = "DV_DATE")
    private String dvDate;

    @Column(name = "STATUS")
    private String status; 

    // Default Constructor
    public Employee() {}

    // Getters & Setters
    public int getPersonNo() {
        return personNo;
    }

    public void setPersonNo(int personNo) {
        this.personNo = personNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getMedical() {
        return medical;
    }

    public void setMedical(double medical) {
        this.medical = medical;
    }

    public double getInsurance() {
        return insurance;
    }

    public void setInsurance(double insurance) {
        this.insurance = insurance;
    }

    // --- GETTERS & SETTERS FOR NEW FIELDS ---
    public double getItaxPercent() {
        return itaxPercent;
    }

    public void setItaxPercent(double itaxPercent) {
        this.itaxPercent = itaxPercent;
    }

    public double getNetAmount() {
        return netAmount;
    }

    public void setNetAmount(double netAmount) {
        this.netAmount = netAmount;
    }
    // ---------------------------------------

    public String getBillNo() {
        return billNo;
    }

    public void setBillNo(String billNo) {
        this.billNo = billNo;
    }

    public String getBillDate() {
        return billDate;
    }

    public void setBillDate(String billDate) {
        this.billDate = billDate;
    }

    public String getDvNo() {
        return dvNo;
    }

    public void setDvNo(String dvNo) {
        this.dvNo = dvNo;
    }

    public String getDvDate() {
        return dvDate;
    }

    public void setDvDate(String dvDate) {
        this.dvDate = dvDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}