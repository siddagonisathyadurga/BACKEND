package com.example.salary_bill_backend.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "BILL")
public class Bill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "BILL_NO")
    private String billNo;

    @Column(name = "BILL_DATE")
    private String billDate;

    @ElementCollection
    @CollectionTable(name = "BILL_EMPLOYEES", joinColumns = @JoinColumn(name = "bill_id"))
    @Column(name = "EMPLOYEE_ID")
    private List<Long> employeeIds;

    @Column(name = "TOTAL_AMOUNT")
    private Double totalAmount;

    public Bill() {}

    public Bill(String billNo, String billDate, List<Long> employeeIds, Double totalAmount) {
        this.billNo = billNo;
        this.billDate = billDate;
        this.employeeIds = employeeIds;
        this.totalAmount = totalAmount;
    }

    public Long getId() {
        return id;
    }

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

    public List<Long> getEmployeeIds() {
        return employeeIds;
    }

    public void setEmployeeIds(List<Long> employeeIds) {
        this.employeeIds = employeeIds;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }
}
