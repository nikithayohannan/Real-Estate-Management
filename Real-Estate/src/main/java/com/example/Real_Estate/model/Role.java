package com.example.Real_Estate.model;

import jakarta.persistence.*;

@Entity
@Table(name = "roles")
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String name; // e.g. ADMIN, AGENT, CUSTOMER

    // ✅ JPA requires a no-args constructor
    public Role() { }

    // ✅ Convenience constructor for seeding
    public Role(String name) {
        this.name = name;
    }

    // Optional: keep this if you want to set both id + name
    public Role(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
