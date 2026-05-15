package dao;

import models.Student;
import database.DatabaseConfig;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * StudentDAO Class - Data Access Object for Student operations
 * Handles all CRUD operations for student records
 */
public class StudentDAO {
    
    /**
     * Add a new student to the database
     * @param student Student object to add
     * @return true if successful, false otherwise
     */
    public static boolean addStudent(Student student) {
        String sql = "INSERT INTO students (first_name, last_name, email, phone, date_of_birth, enrollment_date, course, status) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, student.getFirstName());
            pstmt.setString(2, student.getLastName());
            pstmt.setString(3, student.getEmail());
            pstmt.setString(4, student.getPhone());
            pstmt.setDate(5, student.getDateOfBirth());
            pstmt.setDate(6, student.getEnrollmentDate());
            pstmt.setString(7, student.getCourse());
            pstmt.setString(8, student.getStatus() != null ? student.getStatus() : "Active");
            
            int rowsInserted = pstmt.executeUpdate();
            return rowsInserted > 0;
            
        } catch (SQLException e) {
            System.err.println("Error adding student: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Retrieve all students from the database
     * @return List of Student objects
     */
    public static List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students ORDER BY student_id DESC";
        
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Student student = new Student(
                    rs.getInt("student_id"),
                    rs.getString("first_name"),
                    rs.getString("last_name"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getDate("date_of_birth"),
                    rs.getDate("enrollment_date"),
                    rs.getString("course"),
                    rs.getString("status")
                );
                students.add(student);
            }
            
        } catch (SQLException e) {
            System.err.println("Error retrieving students: " + e.getMessage());
        }
        
        return students;
    }
    
    /**
     * Search students by first name
     * @param firstName First name to search
     * @return List of matching Student objects
     */
    public static List<Student> searchByFirstName(String firstName) {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students WHERE first_name LIKE ? ORDER BY student_id DESC";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, "%" + firstName + "%");
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Student student = new Student(
                    rs.getInt("student_id"),
                    rs.getString("first_name"),
                    rs.getString("last_name"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getDate("date_of_birth"),
                    rs.getDate("enrollment_date"),
                    rs.getString("course"),
                    rs.getString("status")
                );
                students.add(student);
            }
            
        } catch (SQLException e) {
            System.err.println("Error searching by first name: " + e.getMessage());
        }
        
        return students;
    }
    
    /**
     * Search students by email
     * @param email Email to search
     * @return List of matching Student objects
     */
    public static List<Student> searchByEmail(String email) {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students WHERE email LIKE ? ORDER BY student_id DESC";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, "%" + email + "%");
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Student student = new Student(
                    rs.getInt("student_id"),
                    rs.getString("first_name"),
                    rs.getString("last_name"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getDate("date_of_birth"),
                    rs.getDate("enrollment_date"),
                    rs.getString("course"),
                    rs.getString("status")
                );
                students.add(student);
            }
            
        } catch (SQLException e) {
            System.err.println("Error searching by email: " + e.getMessage());
        }
        
        return students;
    }
    
    /**
     * Get a student by ID
     * @param studentId Student ID to retrieve
     * @return Student object or null if not found
     */
    public static Student getStudentById(int studentId) {
        String sql = "SELECT * FROM students WHERE student_id = ?";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, studentId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new Student(
                    rs.getInt("student_id"),
                    rs.getString("first_name"),
                    rs.getString("last_name"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getDate("date_of_birth"),
                    rs.getDate("enrollment_date"),
                    rs.getString("course"),
                    rs.getString("status")
                );
            }
            
        } catch (SQLException e) {
            System.err.println("Error retrieving student by ID: " + e.getMessage());
        }
        
        return null;
    }
    
    /**
     * Update an existing student record
     * @param student Student object with updated information
     * @return true if successful, false otherwise
     */
    public static boolean updateStudent(Student student) {
        String sql = "UPDATE students SET first_name = ?, last_name = ?, email = ?, phone = ?, " +
                     "date_of_birth = ?, enrollment_date = ?, course = ?, status = ? WHERE student_id = ?";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, student.getFirstName());
            pstmt.setString(2, student.getLastName());
            pstmt.setString(3, student.getEmail());
            pstmt.setString(4, student.getPhone());
            pstmt.setDate(5, student.getDateOfBirth());
            pstmt.setDate(6, student.getEnrollmentDate());
            pstmt.setString(7, student.getCourse());
            pstmt.setString(8, student.getStatus());
            pstmt.setInt(9, student.getStudentId());
            
            int rowsUpdated = pstmt.executeUpdate();
            return rowsUpdated > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating student: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Delete a student record
     * @param studentId Student ID to delete
     * @return true if successful, false otherwise
     */
    public static boolean deleteStudent(int studentId) {
        String sql = "DELETE FROM students WHERE student_id = ?";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, studentId);
            int rowsDeleted = pstmt.executeUpdate();
            return rowsDeleted > 0;
            
        } catch (SQLException e) {
            System.err.println("Error deleting student: " + e.getMessage());
            return false;
        }
    }
}
