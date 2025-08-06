package com.example.myschool.controller;

import com.example.myschool.model.Grade;
import com.example.myschool.repository.GradeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/grades")
public class GradeController {
    @Autowired
    private GradeRepository repo;

    @PostMapping
    public Grade create(@RequestBody Grade g) { return repo.save(g); }

    @GetMapping
    public List<Grade> all() { return repo.findAll(); }

    @GetMapping("/{id}")
    public Grade get(@PathVariable Long id) { return repo.findById(id).orElse(null); }

    @PutMapping("/{id}")
    public Grade update(@PathVariable Long id, @RequestBody Grade g) {
        g.setId(id); return repo.save(g);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { repo.deleteById(id); }
}
