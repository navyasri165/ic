package com.example.stdmanagementsystem.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.example.stdmanagementsystem.Entity.Student;
import com.example.stdmanagementsystem.Repository.StudentRepository;

@Repository
public class StudentDAO {

    private final StudentRepository repository;

    public StudentDAO(StudentRepository repository) {
        this.repository = repository;
    }

    public Student save(Student student) {
        return repository.save(student);
    }

    public List<Student> getAll() {
        return repository.findAll();
    }

    public Optional<Student> getById(int id) {
        return repository.findById(id);
    }

    public void delete(int id) {
        repository.deleteById(id);
    }
}