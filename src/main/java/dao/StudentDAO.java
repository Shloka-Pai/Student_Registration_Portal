package com.student.dao;

import java.sql.*;
import com.student.model.Student;
import com.student.util.DBConnection;

public class StudentDAO {

    private Connection con;

    public StudentDAO() {
        con = DBConnection.getConnection();
    }

    // Add Student
    public void addStudent(Student s) {

        try {

            String sql = "INSERT INTO students VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, s.getStudentId());
            ps.setString(2, s.getStudentName());
            ps.setString(3, s.getEmail());
            ps.setString(4, s.getPhone());
            ps.setString(5, s.getDepartment());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Added Successfully");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View Students
    public void viewStudents() {

        try {

            String sql = "SELECT * FROM students";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getInt("student_id") + " | "
                        + rs.getString("student_name") + " | "
                        + rs.getString("email") + " | "
                        + rs.getString("phone") + " | "
                        + rs.getString("department"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete Student
    public void deleteStudent(int id) {

        try {

            String sql = "DELETE FROM students WHERE student_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Deleted Successfully");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}