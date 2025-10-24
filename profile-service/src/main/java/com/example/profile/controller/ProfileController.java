package com.example.profile.controller;

import com.example.profile.model.Profile;
import com.example.profile.repository.ProfileRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {

    private final ProfileRepository repo;

    public ProfileController(ProfileRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Profile> list() { return repo.findAll(); }

    @PostMapping
    public Profile create(@RequestBody Profile p) { return repo.save(p); }

    @GetMapping("/{id}")
    public ResponseEntity<Profile> get(@PathVariable UUID id){
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}
