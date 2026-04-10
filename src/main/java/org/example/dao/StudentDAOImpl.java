package org.example.dao;

import org.example.model.Student;
import org.example.util.dbConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAOImpl implements StudentDAO {
@Override
    public void addStudent(Student s) {
        try {
            Connection con = dbConnection.getConnection();
            if (con != null) {
                System.out.println("DB connected");
            }else {
                System.out.println("DB Not connected");
            }
            String sql = "INSERT INTO student(name,email,phone,course) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getPhone());
            ps.setString(4, s.getCourse());

            int rows = ps.executeUpdate();
            System.out.println(rows +" row inserted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
@Override
    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();

        try {
            Connection con = dbConnection.getConnection();
            String sql = "SELECT * FROM student";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                Student s = new Student();
                s.setId(rs.getInt("id"));
                s.setName(rs.getString("name"));
                s.setEmail(rs.getString("email"));
                s.setPhone(rs.getString("phone"));
                s.setCourse(rs.getString("course"));

                list.add(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
@Override
    public void deleteStudent(int id) {
    try {
        Connection con = dbConnection.getConnection();
        String sql = "DELETE FROM student WHERE id=?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);

        ps.executeUpdate();
        System.out.println("Deleted");

    } catch (Exception e) {
        e.printStackTrace();
    }
}
@Override

        public void updateStudent(int id, String email, String phone) {
            try (Connection con = dbConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(
                         "UPDATE student SET email=?, phone=? WHERE id=?")) {

                ps.setString(1, email);
                ps.setString(2, phone);
                ps.setInt(3, id);

                ps.executeUpdate();
                System.out.println("Updated");

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

@Override
    public List<Student> searchStudent(String name) {
        List<Student> list = new ArrayList<>();

        try {
            Connection con = dbConnection.getConnection();
            String sql = "SELECT * FROM student WHERE name LIKE ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + name + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Student s = new Student();
                s.setId(rs.getInt("id"));
                s.setName(rs.getString("name"));
                s.setEmail(rs.getString("email"));
                s.setPhone(rs.getString("phone"));
                s.setCourse(rs.getString("course"));

                list.add(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
