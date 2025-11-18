package com.example.cr.repository;

import com.example.cr.model.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.awt.print.Pageable;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student,Long> {

    List<Student> findBySearch(String keyword, Sort sort);

    Page<Student> findBySearch(String keyword, Pageable pageable);
}
