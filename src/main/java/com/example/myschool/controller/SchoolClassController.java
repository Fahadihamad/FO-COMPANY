package com.example.myschool.controller;

import com.example.myschool.model.SchoolClass;
import com.example.myschool.repository.SchoolClassRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/classes")
public class SchoolClassController {
    @Autowired
    private SchoolClassRepository repo;

    @PostMapping
    public SchoolClass create(@RequestBody SchoolClass c) { return repo.save(c); }

    @GetMapping
    public List<SchoolClass> all() { return repo.findAll(); }

    @GetMapping("/{id}")
    public SchoolClass get(@PathVariable Long id) { return repo.findById(id).orElse(null); }

    @PutMapping("/{id}")
    public SchoolClass update(@PathVariable Long id, @RequestBody SchoolClass c) {
        c.setId(id); return repo.save(c);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { repo.deleteById(id); }
}
