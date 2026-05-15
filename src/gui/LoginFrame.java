package gui;

import dao.UserDAO;
import models.User;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * LoginFrame - Login interface for the application
 * Users enter credentials to authenticate
 */
public class LoginFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton exitButton;
    private JLabel messageLabel;
    private User loggedInUser;
    
    public LoginFrame() {
        initializeUI();
    }
    
    /**
     * Initialize the UI components
     */
    private void initializeUI() {
        setTitle("Student Information Management System - Login");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        
        // Main Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(new Color(240, 240, 240));
        
        // Title Label
        JLabel titleLabel = new JLabel("Student Information Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setBounds(50, 20, 400, 30);
        mainPanel.add(titleLabel);
        
        // Subtitle Label
        JLabel subtitleLabel = new JLabel("User Login");
        subtitleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        subtitleLabel.setBounds(200, 50, 100, 20);
        mainPanel.add(subtitleLabel);
        
        // Username Label and Field
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(50, 90, 100, 25);
        mainPanel.add(usernameLabel);
        
        usernameField = new JTextField();
        usernameField.setBounds(150, 90, 250, 25);
        mainPanel.add(usernameField);
        
        // Password Label and Field
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(50, 130, 100, 25);
        mainPanel.add(passwordLabel);
        
        passwordField = new JPasswordField();
        passwordField.setBounds(150, 130, 250, 25);
        mainPanel.add(passwordField);
        
        // Message Label
        messageLabel = new JLabel("");
        messageLabel.setForeground(Color.RED);
        messageLabel.setBounds(50, 165, 350, 25);
        mainPanel.add(messageLabel);
        
        // Login Button
        loginButton = new JButton("Login");
        loginButton.setBounds(150, 200, 100, 35);
        loginButton.setBackground(new Color(50, 150, 250));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Arial", Font.BOLD, 12));
        loginButton.addActionListener(new LoginActionListener());
        mainPanel.add(loginButton);
        
        // Exit Button
        exitButton = new JButton("Exit");
        exitButton.setBounds(260, 200, 100, 35);
        exitButton.setBackground(new Color(200, 50, 50));
        exitButton.setForeground(Color.WHITE);
        exitButton.setFont(new Font("Arial", Font.BOLD, 12));
        exitButton.addActionListener(e -> System.exit(0));
        mainPanel.add(exitButton);
        
        // Info Label
        JLabel infoLabel = new JLabel("Demo: username=admin, password=admin123");
        infoLabel.setFont(new Font("Arial", Font.ITALIC, 10));
        infoLabel.setForeground(new Color(100, 100, 100));
        infoLabel.setBounds(50, 250, 400, 15);
        mainPanel.add(infoLabel);
        
        add(mainPanel);
        setVisible(true);
    }
    
    /**
     * Inner class to handle login button clicks
     */
    private class LoginActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());
            
            // Input validation
            if (username.isEmpty() || password.isEmpty()) {
                messageLabel.setText("Please enter username and password");
                messageLabel.setForeground(Color.RED);
                return;
            }
            
            // Authenticate user
            User user = UserDAO.authenticateUser(username, password);
            
            if (user != null) {
                loggedInUser = user;
                messageLabel.setText("Login successful! Opening dashboard...");
                messageLabel.setForeground(new Color(0, 150, 0));
                
                // Open main dashboard after short delay
                Timer timer = new Timer(1000, event -> {
                    LoginFrame.this.dispose();
                    new DashboardFrame(user);
                });
                timer.setRepeats(false);
                timer.start();
            } else {
                messageLabel.setText("Invalid username or password");
                messageLabel.setForeground(Color.RED);
                passwordField.setText("");
            }
        }
    }
}
