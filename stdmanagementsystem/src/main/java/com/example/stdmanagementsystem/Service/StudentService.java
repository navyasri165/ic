package com.example.studentmanagement.service;

import com.example.studentmanagement.dao.StudentDAO;
import com.example.studentmanagement.entity.Student;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class StudentService {

    private final StudentDAO DAO;

    public StudentService(StudentDAO DAO) {
        this.DAO = DAO;
    }

    // Add student
    public Student addStudent(Student student) {

        if (DAO.emailExists(student.getEmail())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Email already exists");
        }

        return DAO.save(student);
    }

    // Get all students
    public List<Student> getAllStudents() {
        return DAO.getAll();
    }

    // Get student by ID
    public Student getStudentById(int id) {

        return DAO.getById(id).orElseThrow(() ->
            new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Student not found"));
    }

    // Update student
    public Student updateStudent(int id, Student student) {

        Student oldStudent = getStudentById(id);

        if (!oldStudent.getEmail().equalsIgnoreCase(student.getEmail())
                && DAO.emailExists(student.getEmail())) {

            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Email already exists");
        }

        oldStudent.setStudentName(student.getStudentName());
        oldStudent.setEmail(student.getEmail());
        oldStudent.setPhoneNumber(student.getPhoneNumber());
        oldStudent.setDepartment(student.getDepartment());
        oldStudent.setYear(student.getYear());
        oldStudent.setAdmissionDate(student.getAdmissionDate());
        oldStudent.setFeeStatus(student.getFeeStatus());

        return DAO.save(oldStudent);
    }

    // Delete student
    public void deleteStudent(int id) {

        getStudentById(id);
        DAO.delete(id);
    }

    // Search by department
    public List<Student> getByDepartment(String department) {
        return DAO.getByDepartment(department);
    }

    // Search by fee status
    public List<Student> getByFeeStatus(String status) {
        return DAO.getByFeeStatus(status);
    }
}