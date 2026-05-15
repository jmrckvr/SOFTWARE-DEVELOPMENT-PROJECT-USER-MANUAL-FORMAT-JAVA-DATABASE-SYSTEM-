package application;

import gui.LoginFrame;
import database.DatabaseConfig;
import javax.swing.*;

/**
 * StudentManagementApp - Main application entry point
 * Starts the Student Information Management System
 */
public class StudentManagementApp {
    
    public static void main(String[] args) {
        // Set look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Test database connection on startup
        System.out.println("Initializing Student Information Management System...");
        System.out.println("Testing database connection...");
        
        if (DatabaseConfig.testConnection()) {
            System.out.println("Database connection successful!");
            System.out.println("Launching application...");
            
            // Schedule the GUI creation on the Event Dispatch Thread
            SwingUtilities.invokeLater(() -> {
                new LoginFrame();
            });
        } else {
            System.err.println("Failed to connect to database!");
            System.err.println("Please ensure:");
            System.err.println("1. MySQL Server is running");
            System.err.println("2. Database 'student_db' exists");
            System.err.println("3. JDBC driver is properly configured");
            System.err.println("4. Database credentials are correct in DatabaseConfig.java");
            
            JOptionPane.showMessageDialog(null, 
                "Database Connection Failed!\n\n" +
                "Please ensure:\n" +
                "1. MySQL Server is running\n" +
                "2. Database 'student_db' exists\n" +
                "3. Check DatabaseConfig.java for correct credentials",
                "Connection Error",
                JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }
    }
}
