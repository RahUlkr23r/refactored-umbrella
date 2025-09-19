package com.user.service.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



@Entity
@Table(name = "users")
@Data 
@NoArgsConstructor
@AllArgsConstructor                    // Lombok: generates getters, setters, toString, equals, hashCode
    // Lombok: generates all-args constructor
public class User {

    @Id
    @Column(name = "id", nullable = false, unique = true)
    private String userId;

    @Column(name = "name", nullable = false)
    private String name;   // ✅ variable names should follow camelCase convention

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "about")
    private String about;
}
