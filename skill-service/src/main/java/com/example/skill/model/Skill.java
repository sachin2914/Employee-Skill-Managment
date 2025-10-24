package com.example.skill.model;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name="skills")
public class Skill {
    @Id
    @GeneratedValue
    private UUID id;
    private String name;
    private String description;
    // getters/setters
    public UUID getId(){return id;}
    public void setId(UUID id){this.id=id;}
    public String getName(){return name;}
    public void setName(String n){this.name=n;}
    public String getDescription(){return description;}
    public void setDescription(String d){this.description=d;}
}
