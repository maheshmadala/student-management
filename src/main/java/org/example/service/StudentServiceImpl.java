package org.example.service;

import org.example.dao.StudentDAO;
import org.example.dao.StudentDAOImpl;
import org.example.model.Student;

import java.util.List;

public class StudentServiceImpl implements StudentService {

    StudentDAO dao = new StudentDAOImpl();
@Override
    public void addStudent(Student s) {
        dao.addStudent(s);
    }
    @Override
    public void updateStudent(int id, String email,String phone){
    dao.updateStudent(id,email,phone);
    }
    @Override

    public List<Student> getAllStudents() {
        return dao.getAllStudents();
    }
    @Override

    public void deleteStudent(int id) {
        dao.deleteStudent(id);
    }
    @Override

    public List<Student>
    searchStudent(String name) {
        return dao.searchStudent(name);
    }
}