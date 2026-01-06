package com.example.salary_bill_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.salary_bill_backend.model.Bill;

@Repository
public interface BillRepository extends JpaRepository<Bill, Long> {
}
