package com.example.salary_bill_backend.repository;

import com.example.salary_bill_backend.model.DV;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DVRepository extends JpaRepository<DV, Long> {
}
