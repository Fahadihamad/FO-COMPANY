package com.example.myschool.controller;

import com.example.myschool.model.Subject;
import com.example.myschool.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/subjects")
public class SubjectController {
    @Autowired
    private SubjectRepository repo;

    @PostMapping
    public Subject create(@RequestBody Subject s) { return repo.save(s); }

    @GetMapping
    public List<Subject> all() { return repo.findAll(); }

    @GetMapping("/{id}")
    public Subject get(@PathVariable Long id) { return repo.findById(id).orElse(null); }

    @PutMapping("/{id}")
    public Subject update(@PathVariable Long id, @RequestBody Subject s) {
        s.setId(id); return repo.save(s);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { repo.deleteById(id); }
}
