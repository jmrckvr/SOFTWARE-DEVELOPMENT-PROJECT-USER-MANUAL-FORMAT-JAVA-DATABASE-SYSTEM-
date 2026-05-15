package gui;

import dao.StudentDAO;
import models.Student;
import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * SearchStudentDialog - Dialog for searching student records
 */
public class SearchStudentDialog extends JDialog {
    private DashboardFrame parentFrame;
    private JTextField searchField;
    private JComboBox<String> searchTypeCombo;
    
    public SearchStudentDialog(DashboardFrame parent) {
        super(parent, "Search Student", true);
        this.parentFrame = parent;
        initializeUI();
    }
    
    /**
     * Initialize the UI components
     */
    private void initializeUI() {
        setSize(400, 250);
        setLocationRelativeTo(null);
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(Color.WHITE);
        
        // Title
        JLabel titleLabel = new JLabel("Search Student");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setBounds(20, 10, 200, 30);
        mainPanel.add(titleLabel);
        
        // Search Type
        JLabel typeLabel = new JLabel("Search By:");
        typeLabel.setBounds(20, 50, 100, 25);
        mainPanel.add(typeLabel);
        
        String[] searchTypes = {"First Name", "Email Address", "Student ID"};
        searchTypeCombo = new JComboBox<>(searchTypes);
        searchTypeCombo.setBounds(120, 50, 250, 25);
        mainPanel.add(searchTypeCombo);
        
        // Search Field
        JLabel searchLabel = new JLabel("Enter Search Term:");
        searchLabel.setBounds(20, 90, 150, 25);
        mainPanel.add(searchLabel);
        
        searchField = new JTextField();
        searchField.setBounds(20, 120, 350, 30);
        mainPanel.add(searchField);
        
        // Info Label
        JLabel infoLabel = new JLabel("Example: For First Name search, enter 'John'");
        infoLabel.setFont(new Font("Arial", Font.ITALIC, 10));
        infoLabel.setForeground(new Color(100, 100, 100));
        infoLabel.setBounds(20, 155, 350, 15);
        mainPanel.add(infoLabel);
        
        // Buttons
        JButton searchButton = new JButton("Search");
        searchButton.setBounds(100, 180, 100, 35);
        searchButton.setBackground(new Color(50, 150, 250));
        searchButton.setForeground(Color.WHITE);
        searchButton.setFont(new Font("Arial", Font.BOLD, 12));
        searchButton.addActionListener(e -> performSearch());
        mainPanel.add(searchButton);
        
        JButton cancelButton = new JButton("Cancel");
        cancelButton.setBounds(210, 180, 100, 35);
        cancelButton.setBackground(new Color(150, 150, 150));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setFont(new Font("Arial", Font.BOLD, 12));
        cancelButton.addActionListener(e -> dispose());
        mainPanel.add(cancelButton);
        
        add(mainPanel);
        setVisible(true);
    }
    
    /**
     * Perform the search
     */
    private void performSearch() {
        String searchTerm = searchField.getText();
        
        if (searchTerm.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a search term", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        List<Student> results = null;
        String searchType = (String) searchTypeCombo.getSelectedItem();
        
        try {
            if ("First Name".equals(searchType)) {
                results = StudentDAO.searchByFirstName(searchTerm);
            } else if ("Email Address".equals(searchType)) {
                results = StudentDAO.searchByEmail(searchTerm);
            } else if ("Student ID".equals(searchType)) {
                int studentId = Integer.parseInt(searchTerm);
                Student student = StudentDAO.getStudentById(studentId);
                if (student != null) {
                    results = new java.util.ArrayList<>();
                    results.add(student);
                }
            }
            
            if (results != null && results.size() > 0) {
                parentFrame.displaySearchResults(results);
                JOptionPane.showMessageDialog(this, "Found " + results.size() + " result(s)", "Search Results", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "No records found matching your search criteria", "No Results", JOptionPane.INFORMATION_MESSAGE);
            }
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid Student ID", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
