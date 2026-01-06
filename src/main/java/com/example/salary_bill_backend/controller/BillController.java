package com.example.salary_bill_backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.salary_bill_backend.model.Bill;
import com.example.salary_bill_backend.model.Employee;
import com.example.salary_bill_backend.repository.BillRepository;
import com.example.salary_bill_backend.repository.EmployeeRepository;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/bills")
@CrossOrigin(origins = "http://localhost:3000")
public class BillController {

    @Autowired
    private BillRepository billRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @PostMapping("/save")
    public Bill saveBill(@RequestBody Bill bill) {
        double totalAmount = 0.0;

        if (bill.getEmployeeIds() != null && !bill.getEmployeeIds().isEmpty()) {
            List<Employee> employees = employeeRepository.findAllById(
                bill.getEmployeeIds().stream()
                        .map(Long::intValue)
                        .collect(Collectors.toList())
            );

            totalAmount = employees.stream()
                    .mapToDouble(emp -> emp.getSalary() + emp.getMedical() + emp.getInsurance())
                    .sum();
        }

        bill.setTotalAmount(totalAmount);
        return billRepository.save(bill);
    }

    // ✅ Updated getAllBills() method — returns bills + employee details
    @GetMapping("/all")
    public List<Map<String, Object>> getAllBills() {
        List<Bill> bills = billRepository.findAll();
        List<Map<String, Object>> responseList = new ArrayList<>();

        for (Bill bill : bills) {
            Map<String, Object> billData = new HashMap<>();
            billData.put("id", bill.getId());
            billData.put("billNo", bill.getBillNo());
            billData.put("billDate", bill.getBillDate());
            billData.put("totalAmount", bill.getTotalAmount());
            billData.put("employeeIds", bill.getEmployeeIds());

            // Fetch employees using the stored IDs
            if (bill.getEmployeeIds() != null && !bill.getEmployeeIds().isEmpty()) {
                List<Employee> employees = employeeRepository.findAllById(
                        bill.getEmployeeIds().stream()
                                .map(Long::intValue)
                                .collect(Collectors.toList())
                );
                billData.put("employees", employees);
            } else {
                billData.put("employees", Collections.emptyList());
            }

            responseList.add(billData);
        }

        return responseList;
    }
}
