package com.example.salary_bill_backend.controller;

import java.util.List;

public class DvRequest {
    private String dvNo;
    private String dvDate;
    private List<Integer> employeeIds;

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

    public List<Integer> getEmployeeIds() {
        return employeeIds;
    }

    public void setEmployeeIds(List<Integer> employeeIds) {
        this.employeeIds = employeeIds;
    }
}
