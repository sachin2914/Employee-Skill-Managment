package com.example.skill.controller;

import com.example.skill.model.Skill;
import com.example.skill.repository.SkillRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/skill")
public class SkillController {
    private final SkillRepository repo;
    public SkillController(SkillRepository repo){this.repo=repo;}
    @GetMapping
    public List<Skill> list(){ return repo.findAll(); }
    @PostMapping
    public Skill create(@RequestBody Skill s){ return repo.save(s); }
    @GetMapping("/{id}")
    public Skill get(@PathVariable UUID id){ return repo.findById(id).orElse(null); }
}
