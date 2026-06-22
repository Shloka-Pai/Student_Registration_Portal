package dao;

import com.model.Student;
import com.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    
    public boolean addStudent(Student student) {
        String query = "INSERT INTO students (name, email, phone, address, course) VALUES (?, ?, ?, ?, ?)";
        
        Connection connection = DBConnection.getConnection();
        if (connection == null) {
            System.out.println("Database connection failed!");
            return false;
        }
        
        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getEmail());
            pstmt.setString(3, student.getPhone());
            pstmt.setString(4, student.getAddress());
            pstmt.setString(5, student.getCourse());
            
            int result = pstmt.executeUpdate();
            return result > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBConnection.closeConnection(connection);
        }
    }
    
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String query = "SELECT * FROM students";
        
        Connection connection = DBConnection.getConnection();
        if (connection == null) {
            System.out.println("Database connection failed!");
            return students;
        }
        
        try (PreparedStatement pstmt = connection.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                Student student = new Student();
                student.setId(rs.getInt("id"));
                student.setName(rs.getString("name"));
                student.setEmail(rs.getString("email"));
                student.setPhone(rs.getString("phone"));
                student.setAddress(rs.getString("address"));
                student.setCourse(rs.getString("course"));
                students.add(student);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBConnection.closeConnection(connection);
        }
        return students;
    }
    
    public Student getStudentById(int id) {
        String query = "SELECT * FROM students WHERE id = ?";
        
        Connection connection = DBConnection.getConnection();
        if (connection == null) {
            System.out.println("Database connection failed!");
            return null;
        }
        
        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Student student = new Student();
                student.setId(rs.getInt("id"));
                student.setName(rs.getString("name"));
                student.setEmail(rs.getString("email"));
                student.setPhone(rs.getString("phone"));
                student.setAddress(rs.getString("address"));
                student.setCourse(rs.getString("course"));
                return student;
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBConnection.closeConnection(connection);
        }
        return null;
    }
    
    public boolean deleteStudent(int id) {
        String query = "DELETE FROM students WHERE id = ?";
        
        Connection connection = DBConnection.getConnection();
        if (connection == null) {
            System.out.println("Database connection failed!");
            return false;
        }
        
        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setInt(1, id);
            int result = pstmt.executeUpdate();
            return result > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBConnection.closeConnection(connection);
        }
    }
}