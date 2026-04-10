package org.example.dao;
import org.example.model.Student;
import java.util.List;

public interface StudentDAO {

    void addStudent(Student s);

    List<Student> getAllStudents();

    void deleteStudent(int id);

    List<Student> searchStudent(String name);

    void updateStudent(int id, String email, String phone);
}
