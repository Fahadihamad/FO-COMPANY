package com.example.myschool.repository;

import com.example.myschool.model.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Long> {
    List<Subject> findByTeacherEmail(String email);
    List<Subject> findBySchoolClassId(Long classId);
}
