package gui;

import dao.StudentDAO;
import models.Student;
import javax.swing.*;
import java.awt.*;
import java.sql.Date;
import java.text.SimpleDateFormat;

/**
 * AddStudentDialog - Dialog for adding new students
 */
public class AddStudentDialog extends JDialog {
    private DashboardFrame parentFrame;
    private JTextField firstNameField;
    private JTextField lastNameField;
    private JTextField emailField;
    private JTextField phoneField;
    private JTextField dobField;
    private JTextField enrollmentField;
    private JComboBox<String> courseCombo;
    private JComboBox<String> statusCombo;
    
    public AddStudentDialog(DashboardFrame parent) {
        super(parent, "Add New Student", true);
        this.parentFrame = parent;
        initializeUI();
    }
    
    /**
     * Initialize the UI components
     */
    private void initializeUI() {
        setSize(500, 500);
        setLocationRelativeTo(null);
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(Color.WHITE);
        
        // Title
        JLabel titleLabel = new JLabel("Add New Student");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setBounds(20, 10, 200, 30);
        mainPanel.add(titleLabel);
        
        // First Name
        JLabel firstNameLabel = new JLabel("First Name *:");
        firstNameLabel.setBounds(20, 50, 120, 25);
        mainPanel.add(firstNameLabel);
        
        firstNameField = new JTextField();
        firstNameField.setBounds(150, 50, 320, 25);
        mainPanel.add(firstNameField);
        
        // Last Name
        JLabel lastNameLabel = new JLabel("Last Name *:");
        lastNameLabel.setBounds(20, 85, 120, 25);
        mainPanel.add(lastNameLabel);
        
        lastNameField = new JTextField();
        lastNameField.setBounds(150, 85, 320, 25);
        mainPanel.add(lastNameField);
        
        // Email
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(20, 120, 120, 25);
        mainPanel.add(emailLabel);
        
        emailField = new JTextField();
        emailField.setBounds(150, 120, 320, 25);
        mainPanel.add(emailField);
        
        // Phone
        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setBounds(20, 155, 120, 25);
        mainPanel.add(phoneLabel);
        
        phoneField = new JTextField();
        phoneField.setBounds(150, 155, 320, 25);
        mainPanel.add(phoneField);
        
        // Date of Birth
        JLabel dobLabel = new JLabel("Date of Birth *:");
        dobLabel.setBounds(20, 190, 120, 25);
        mainPanel.add(dobLabel);
        
        dobField = new JTextField("MM/DD/YYYY");
        dobField.setBounds(150, 190, 320, 25);
        mainPanel.add(dobField);
        
        // Enrollment Date
        JLabel enrollmentLabel = new JLabel("Enrollment Date *:");
        enrollmentLabel.setBounds(20, 225, 120, 25);
        mainPanel.add(enrollmentLabel);
        
        enrollmentField = new JTextField("MM/DD/YYYY");
        enrollmentField.setBounds(150, 225, 320, 25);
        mainPanel.add(enrollmentField);
        
        // Course
        JLabel courseLabel = new JLabel("Course *:");
        courseLabel.setBounds(20, 260, 120, 25);
        mainPanel.add(courseLabel);
        
        String[] courses = {"Computer Science", "Engineering", "Business Administration", "Data Science"};
        courseCombo = new JComboBox<>(courses);
        courseCombo.setBounds(150, 260, 320, 25);
        mainPanel.add(courseCombo);
        
        // Status
        JLabel statusLabel = new JLabel("Status:");
        statusLabel.setBounds(20, 295, 120, 25);
        mainPanel.add(statusLabel);
        
        String[] statuses = {"Active", "Inactive", "On Leave"};
        statusCombo = new JComboBox<>(statuses);
        statusCombo.setBounds(150, 295, 320, 25);
        mainPanel.add(statusCombo);
        
        // Required fields note
        JLabel requiredLabel = new JLabel("* Required fields");
        requiredLabel.setFont(new Font("Arial", Font.ITALIC, 10));
        requiredLabel.setForeground(new Color(100, 100, 100));
        requiredLabel.setBounds(20, 330, 150, 15);
        mainPanel.add(requiredLabel);
        
        // Buttons
        JButton saveButton = new JButton("Save");
        saveButton.setBounds(150, 360, 100, 35);
        saveButton.setBackground(new Color(50, 150, 50));
        saveButton.setForeground(Color.WHITE);
        saveButton.setFont(new Font("Arial", Font.BOLD, 12));
        saveButton.addActionListener(e -> saveStudent());
        mainPanel.add(saveButton);
        
        JButton cancelButton = new JButton("Cancel");
        cancelButton.setBounds(260, 360, 100, 35);
        cancelButton.setBackground(new Color(150, 150, 150));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setFont(new Font("Arial", Font.BOLD, 12));
        cancelButton.addActionListener(e -> dispose());
        mainPanel.add(cancelButton);
        
        add(mainPanel);
        setVisible(true);
    }
    
    /**
     * Save the student to the database
     */
    private void saveStudent() {
        // Validation
        if (firstNameField.getText().isEmpty() || lastNameField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all required fields", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            // Parse dates
            SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
            java.util.Date dobUtil = sdf.parse(dobField.getText());
            java.util.Date enrollmentUtil = sdf.parse(enrollmentField.getText());
            
            Date dob = new Date(dobUtil.getTime());
            Date enrollmentDate = new Date(enrollmentUtil.getTime());
            
            // Create student object
            Student student = new Student();
            student.setFirstName(firstNameField.getText());
            student.setLastName(lastNameField.getText());
            student.setEmail(emailField.getText().isEmpty() ? null : emailField.getText());
            student.setPhone(phoneField.getText().isEmpty() ? null : phoneField.getText());
            student.setDateOfBirth(dob);
            student.setEnrollmentDate(enrollmentDate);
            student.setCourse((String) courseCombo.getSelectedItem());
            student.setStatus((String) statusCombo.getSelectedItem());
            
            // Save to database
            if (StudentDAO.addStudent(student)) {
                JOptionPane.showMessageDialog(this, "Student record added successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                parentFrame.refreshStudentTable();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add student record", "Error", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
