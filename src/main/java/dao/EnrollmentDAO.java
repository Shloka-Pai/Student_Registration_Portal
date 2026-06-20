package com.student.dao;

import java.sql.*;
import com.student.model.Enrollment;
import com.student.util.DBConnection;

public class EnrollmentDAO {

    private Connection con;

    public EnrollmentDAO() {
        con = DBConnection.getConnection();
    }

    // Enroll Student
    public void enrollStudent(Enrollment e) {

        try {

            String sql = "INSERT INTO enrollments(student_id,course_id) VALUES(?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, e.getStudentId());
            ps.setInt(2, e.getCourseId());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Student Enrolled Successfully");
            }

        } catch (Exception ex) {

            ex.printStackTrace();
        }
    }

    // View Enrollments
    public void viewEnrollments() {

        try {

            String sql =
                    "SELECT e.enrollment_id, s.student_name, c.course_name " +
                    "FROM enrollments e " +
                    "JOIN students s ON e.student_id=s.student_id " +
                    "JOIN courses c ON e.course_id=c.course_id";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getInt("enrollment_id") + " | "
                        + rs.getString("student_name") + " | "
                        + rs.getString("course_name"));
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}