package dao;

import com.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EnrollDAO {
    
    public boolean enrollStudent(int studentId, int courseId) {
        String query = "INSERT INTO enrollment (student_id, course_id) VALUES (?, ?)";
        
        Connection connection = DBConnection.getConnection();
        if (connection == null) {
            System.out.println("Database connection failed!");
            return false;
        }
        
        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setInt(1, studentId);
            pstmt.setInt(2, courseId);
            
            int result = pstmt.executeUpdate();
            return result > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBConnection.closeConnection(connection);
        }
    }
    
    public List<Integer> getEnrolledCourses(int studentId) {
        List<Integer> courseIds = new ArrayList<>();
        String query = "SELECT course_id FROM enrollment WHERE student_id = ?";
        
        Connection connection = DBConnection.getConnection();
        if (connection == null) {
            System.out.println("Database connection failed!");
            return courseIds;
        }
        
        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setInt(1, studentId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                courseIds.add(rs.getInt("course_id"));
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBConnection.closeConnection(connection);
        }
        return courseIds;
    }
    
    public boolean isEnrolled(int studentId, int courseId) {
        String query = "SELECT * FROM enrollment WHERE student_id = ? AND course_id = ?";
        
        Connection connection = DBConnection.getConnection();
        if (connection == null) {
            System.out.println("Database connection failed!");
            return false;
        }
        
        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setInt(1, studentId);
            pstmt.setInt(2, courseId);
            ResultSet rs = pstmt.executeQuery();
            
            return rs.next();
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBConnection.closeConnection(connection);
        }
    }
}