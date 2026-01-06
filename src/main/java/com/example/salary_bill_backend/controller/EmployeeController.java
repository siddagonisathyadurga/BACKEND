package com.example.salary_bill_backend.controller;

import com.example.salary_bill_backend.model.Employee;
import com.example.salary_bill_backend.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "http://localhost:3000")
public class EmployeeController {

    @Autowired
    private EmployeeRepository employeeRepository;

    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // ✅ Save BILL details to database
    @PostMapping("/saveBill")
    @Transactional
    public String saveBill(@RequestBody BillRequest billRequest) {
        String billNo = billRequest.getBillNo();
        String billDate = billRequest.getBillDate();
        List<Integer> employeeIds = billRequest.getEmployeeIds();

        for (Integer id : employeeIds) {
            Employee emp = employeeRepository.findById(id).orElse(null);
            if (emp != null) {
                emp.setBillNo(billNo);
                emp.setBillDate(billDate);
                emp.setStatus("BILL GENERATED");
                employeeRepository.save(emp); // ✅ this actually commits the change
            }
        }

        return "✅ Bill details saved successfully!";
    }

    // ✅ Save DV details to database
    @PostMapping("/saveDv")
    @Transactional
    public String saveDv(@RequestBody DvRequest dvRequest) {
        String dvNo = dvRequest.getDvNo();
        String dvDate = dvRequest.getDvDate();
        List<Integer> employeeIds = dvRequest.getEmployeeIds();

        for (Integer id : employeeIds) {
            Employee emp = employeeRepository.findById(id).orElse(null);
            if (emp != null) {
                emp.setDvNo(dvNo);
                emp.setDvDate(dvDate);
                emp.setStatus("DV GENERATED");
                employeeRepository.save(emp); // ✅ persist change
            }
        }

        return "✅ DV details saved successfully!";
    }
}
