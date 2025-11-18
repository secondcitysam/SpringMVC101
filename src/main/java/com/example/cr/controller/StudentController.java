package com.example.cr.controller;


import com.example.cr.model.Student;
import com.example.cr.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/stud")
public class StudentController {


    private final StudentService studentService;

    public StudentController(StudentService service)
    {
        this.studentService = service;
    }


    @PostMapping("/add")
    public ResponseEntity<Student> addStud(@Valid @RequestBody Student student)
    {
        return ResponseEntity.ok(studentService.addStudent(student));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id)
    {

        Optional<Student> student = studentService.getStudById(id);

        if(!student.isPresent())
        {
            return ResponseEntity.status(404).body("Not Found with give id");


        }

        return ResponseEntity.ok(student.get());
    }

    @GetMapping("/all")
    public ResponseEntity<List<Student>> getAll()
    {

        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/pages")
    public ResponseEntity<Page<Student>> getAllPages(@RequestParam int page, @RequestParam int size)
    {

        return ResponseEntity.ok(studentService.getStudPage(page,size));
    }

    @GetMapping("/pages/sort")
    public ResponseEntity<Page<Student>> getPageSort(@RequestParam int page , @RequestParam int size , @RequestParam(defaultValue = "id")String sortBy , @RequestParam(defaultValue = "asc")String dir)
    {
        return ResponseEntity.ok(studentService.getStudPageSort(page,size,sortBy,dir));
    }

    @GetMapping("/pages/sort/filter")
    public ResponseEntity<Page<Student>> getPageSortFilter(

            @RequestParam int page,
            @RequestParam int size ,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String dir,
            @RequestParam(defaultValue = "") String key
    )
    {

        return ResponseEntity.ok(studentService.getStudPageSortFilter(page,size,sortBy,dir,key));
    }

    @GetMapping("/sort/filter")
    public ResponseEntity<List<Student>> getSortFilter(@RequestParam(defaultValue = "id") String sortBy,@RequestParam(defaultValue = "asc") String dir ,@RequestParam(defaultValue = "") String key)
    {

        return ResponseEntity.ok(studentService.getStudSortFilter(sortBy,dir,key));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStud(@PathVariable Long id,@RequestBody Student student)
    {
        String status = studentService.updateStud(id,student);

        return ResponseEntity.ok(status);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteId(@PathVariable Long id)
    {
        boolean status = studentService.deleteById(id);

        return status
                ? ResponseEntity.ok("Employee Deleted Successfully")
                : ResponseEntity.status(404).body("Employee Not FOund");
    }

    @DeleteMapping("/delete-all")
    public ResponseEntity<?> deleteAll()
    {
        return ResponseEntity.ok(studentService.deleteAll());
    }



}
