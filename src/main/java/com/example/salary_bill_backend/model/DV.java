package com.example.salary_bill_backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "DV")
public class DV {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "DV_NAME")
    private String dvName;

    @Column(name = "DESCRIPTION")
    private String description;

    public DV() {}

    public DV(String dvName, String description) {
        this.dvName = dvName;
        this.description = description;
    }

    // Getters and setters
    public Long getId() { return id; }
    public String getDvName() { return dvName; }
    public void setDvName(String dvName) { this.dvName = dvName; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
