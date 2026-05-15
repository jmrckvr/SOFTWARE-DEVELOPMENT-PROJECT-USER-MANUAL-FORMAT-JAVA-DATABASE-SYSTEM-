package gui;

import models.User;
import dao.StudentDAO;
import models.Student;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * DashboardFrame - Main dashboard after successful login
 * Provides access to all system modules
 */
public class DashboardFrame extends JFrame {
    private User currentUser;
    private JPanel contentPanel;
    private JTable studentTable;
    private DefaultTableModel tableModel;
    
    public DashboardFrame(User user) {
        this.currentUser = user;
        initializeUI();
    }
    
    /**
     * Initialize the UI components
     */
    private void initializeUI() {
        setTitle("Student Information Management System - Dashboard");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        // Top Panel with title and user info
        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(50, 100, 150));
        topPanel.setPreferredSize(new Dimension(0, 60));
        topPanel.setLayout(null);
        
        JLabel titleLabel = new JLabel("Student Information Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBounds(20, 10, 400, 25);
        topPanel.add(titleLabel);
        
        JLabel welcomeLabel = new JLabel("Welcome, " + currentUser.getUsername() + " (" + currentUser.getRole() + ")");
        welcomeLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        welcomeLabel.setForeground(Color.WHITE);
        welcomeLabel.setBounds(20, 35, 300, 20);
        topPanel.add(welcomeLabel);
        
        // Left Panel with Navigation
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBackground(new Color(200, 200, 200));
        leftPanel.setPreferredSize(new Dimension(150, 0));
        
        JLabel menuLabel = new JLabel("Menu");
        menuLabel.setFont(new Font("Arial", Font.BOLD, 14));
        menuLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        leftPanel.add(Box.createVerticalStrut(10));
        leftPanel.add(menuLabel);
        leftPanel.add(Box.createVerticalStrut(20));
        
        JButton dashboardBtn = createMenuButton("Dashboard");
        dashboardBtn.addActionListener(e -> loadDashboard());
        leftPanel.add(dashboardBtn);
        leftPanel.add(Box.createVerticalStrut(10));
        
        JButton addStudentBtn = createMenuButton("Add Student");
        addStudentBtn.addActionListener(e -> openAddStudentDialog());
        leftPanel.add(addStudentBtn);
        leftPanel.add(Box.createVerticalStrut(10));
        
        JButton viewAllBtn = createMenuButton("View All");
        viewAllBtn.addActionListener(e -> loadAllStudents());
        leftPanel.add(viewAllBtn);
        leftPanel.add(Box.createVerticalStrut(10));
        
        JButton searchBtn = createMenuButton("Search");
        searchBtn.addActionListener(e -> openSearchDialog());
        leftPanel.add(searchBtn);
        leftPanel.add(Box.createVerticalStrut(10));
        
        JButton logoutBtn = createMenuButton("Logout");
        logoutBtn.setBackground(new Color(200, 50, 50));
        logoutBtn.addActionListener(e -> logout());
        leftPanel.add(Box.createVerticalGlue());
        leftPanel.add(logoutBtn);
        leftPanel.add(Box.createVerticalStrut(10));
        
        // Content Panel
        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(Color.WHITE);
        
        // Table for displaying students
        tableModel = new DefaultTableModel();
        tableModel.addColumn("ID");
        tableModel.addColumn("First Name");
        tableModel.addColumn("Last Name");
        tableModel.addColumn("Email");
        tableModel.addColumn("Phone");
        tableModel.addColumn("Course");
        tableModel.addColumn("Status");
        tableModel.addColumn("Actions");
        
        studentTable = new JTable(tableModel);
        studentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(studentTable);
        contentPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Assemble main panel
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(leftPanel, BorderLayout.WEST);
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        
        add(mainPanel);
        
        // Load initial dashboard
        loadDashboard();
        setVisible(true);
    }
    
    /**
     * Create a styled menu button
     */
    private JButton createMenuButton(String text) {
        JButton button = new JButton(text);
        button.setMaximumSize(new Dimension(130, 40));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setBackground(new Color(100, 150, 200));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 11));
        return button;
    }
    
    /**
     * Load the dashboard view
     */
    private void loadDashboard() {
        contentPanel.removeAll();
        
        JPanel dashPanel = new JPanel(new BorderLayout());
        dashPanel.setBackground(Color.WHITE);
        
        JLabel dashLabel = new JLabel("Dashboard - Welcome to Student Information Management System");
        dashLabel.setFont(new Font("Arial", Font.BOLD, 16));
        dashLabel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        dashPanel.add(dashLabel, BorderLayout.NORTH);
        
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        infoPanel.add(new JLabel("Current User: " + currentUser.getUsername()));
        infoPanel.add(Box.createVerticalStrut(10));
        infoPanel.add(new JLabel("Role: " + currentUser.getRole()));
        infoPanel.add(Box.createVerticalStrut(20));
        infoPanel.add(new JLabel("Quick Start:"));
        infoPanel.add(new JLabel("1. Click 'Add Student' to register a new student"));
        infoPanel.add(new JLabel("2. Click 'View All' to see all student records"));
        infoPanel.add(new JLabel("3. Click 'Search' to find specific students"));
        
        dashPanel.add(infoPanel, BorderLayout.CENTER);
        contentPanel.add(dashPanel, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }
    
    /**
     * Load all students into the table
     */
    private void loadAllStudents() {
        tableModel.setRowCount(0);
        List<Student> students = StudentDAO.getAllStudents();
        
        for (Student student : students) {
            tableModel.addRow(new Object[]{
                student.getStudentId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getPhone(),
                student.getCourse(),
                student.getStatus(),
                "Edit/Delete"
            });
        }
        
        contentPanel.removeAll();
        JScrollPane scrollPane = new JScrollPane(studentTable);
        contentPanel.add(scrollPane, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }
    
    /**
     * Open dialog to add a new student
     */
    private void openAddStudentDialog() {
        new AddStudentDialog(this);
    }
    
    /**
     * Open dialog to search for students
     */
    private void openSearchDialog() {
        new SearchStudentDialog(this);
    }
    
    /**
     * Refresh the student table display
     */
    public void refreshStudentTable() {
        loadAllStudents();
    }
    
    /**
     * Refresh with search results
     */
    public void displaySearchResults(List<Student> students) {
        tableModel.setRowCount(0);
        
        for (Student student : students) {
            tableModel.addRow(new Object[]{
                student.getStudentId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getPhone(),
                student.getCourse(),
                student.getStatus(),
                "Edit/Delete"
            });
        }
        
        contentPanel.removeAll();
        JScrollPane scrollPane = new JScrollPane(studentTable);
        contentPanel.add(scrollPane, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }
    
    /**
     * Logout and return to login screen
     */
    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", 
                                                     "Confirm Logout", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            this.dispose();
            new LoginFrame();
        }
    }
}
