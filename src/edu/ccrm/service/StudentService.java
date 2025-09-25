package edu.ccrm.service;

import java.util.ArrayList;
import java.util.List;
import edu.ccrm.domain.Student;

public class StudentService {
    private List<Student> students = new ArrayList<>();
    private int nextStudentId = 1;

    public void addStudent(String regNo, String fullName, String email) {
        Student newStudent = new Student(nextStudentId++, regNo, fullName, email);
        students.add(newStudent);
    }

    public List<Student> getAllStudents() {
        return students;
    }
}