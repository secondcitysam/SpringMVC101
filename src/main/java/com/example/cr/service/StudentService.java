package com.example.cr.service;


import com.example.cr.model.Student;
import com.example.cr.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private  final StudentRepository studentRepository;

    public StudentService(StudentRepository  studentRepository)
    {
        this.studentRepository = studentRepository;
    }


    //add
    public Student addStudent(Student student)
    {
        return studentRepository.save(student);
    }

    //getById
    public Optional<Student> getStudById(Long id)
    {

       return studentRepository.findById(id);
    }

    //getAll

    public List<Student> getAllStudents()
    {
        return studentRepository.findAll();
    }

    //getAllInPages

    public Page<Student> getStudPage(int page,int size)
    {
        Pageable pageable = PageRequest.of(page,size);

        return studentRepository.findAll(pageable);
    }

    //pagination + sorting

    public Page<Student> getStudPageSort(int page,int size,String sortBy,String direction)

    {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page,size,sort);

        return studentRepository.findAll(pageable);
    }

    //pagination + sorting + filtering

    public Page<Student> getStudPageSortFilter(int page,int size,String sortBy,String dir,String keyword)
    {

        Sort sort = dir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
        : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page,size,sort);

        return studentRepository.findAll(pageable);
    }

    // sorting + filtering only

    public List<Student> getStudSortFilter(String sortBy,String dir,String keyword)
    {
        Sort sort = dir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        if(keyword==null || keyword.trim().isEmpty())
        {
            return studentRepository.findAll(sort);
        }
        return studentRepository.findBySearch(keyword,sort);


    }

    // update Student

    public String updateStud(Long id,Student student)
    {

        Optional<Student> stud = studentRepository.findById(id);

        if(stud==null || stud.toString().isEmpty())
        {
            return "No student found with given id : "  + id ;
        }
        else
        {
            studentRepository.save(student);
            return "Student Updated with id : " + id;
        }


    }

    //deleteById

    public boolean deleteById(Long id)
    {

        Optional<Student> student = studentRepository.findById(id);

        if(student==null || student.toString().isEmpty())
        {
            return false;
        }

        studentRepository.deleteById(id);
        return true;
    }

    //deleteAll

    public boolean deleteAll()
    {
        studentRepository.deleteAll();
        return true;
    }



}
