package com.example.profile.model;

import jakarta.persistence.*;
import java.util.UUID;
import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Entity
@Table(name = "profiles")
@Data               // Generates getters, setters, toString, equals, hashCode
@NoArgsConstructor  // Generates no-args constructor
@AllArgsConstructor // Generates all-args constructor
@Builder            // Optional: enables builder pattern
public class Profile {

    @Id
    @GeneratedValue
    private UUID id;

    private String fullName;

    private String department;

    private String designation;

    private String phone;
}
