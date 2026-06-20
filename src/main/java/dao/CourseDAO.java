package com.student.dao;

import java.sql.*;
import com.student.model.Course;
import com.student.util.DBConnection;

public class CourseDAO {

    private Connection con;

    public CourseDAO() {
        con = DBConnection.getConnection();
    }

    // Add Course
    public void addCourse(Course c) {

        try {

            String sql = "INSERT INTO courses VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, c.getCourseId());
            ps.setString(2, c.getCourseName());
            ps.setInt(3, c.getCredits());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Course Added Successfully");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View Courses
    public void viewCourses() {

        try {

            String sql = "SELECT * FROM courses";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getInt("course_id") + " | "
                        + rs.getString("course_name") + " | "
                        + rs.getInt("credits"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}