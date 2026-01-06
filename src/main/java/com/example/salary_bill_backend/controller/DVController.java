package com.example.salary_bill_backend.controller;

import com.example.salary_bill_backend.model.DV;
import com.example.salary_bill_backend.repository.DVRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dvs")
@CrossOrigin(origins = "*")
public class DVController {

    @Autowired
    private DVRepository dvRepository;

    @GetMapping("/all")
    public List<DV> getAllDvs() {
        return dvRepository.findAll();
    }

    @PostMapping("/save")
    public DV saveDv(@RequestBody DV dv) {
        return dvRepository.save(dv);
    }
}
