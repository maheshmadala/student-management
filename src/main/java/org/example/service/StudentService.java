package org.example.service;

import org.example.model.Student;
import java.util.List;

public interface StudentService {

    void addStudent(Student s);
    void updateStudent(int id,String email,String phone);
    void deleteStudent(int id);
    List<Student> getAllStudents();
    List<Student> searchStudent(String name);
}
