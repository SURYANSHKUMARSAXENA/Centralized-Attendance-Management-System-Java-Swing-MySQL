package ams.ui;

import ams.db.DBConnection;
import ams.modules.admin.AdminDashboard;
import ams.modules.faculty.FacultyDashboard;
import ams.modules.student.StudentDashboard;
import ams.util.AccessControl;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class LoginFrame extends JFrame {
    private JTextField userField;
    private JPasswordField passwordField;
    private JComboBox<String> roleCombo;
    private JButton loginButton;
    private JButton exitButton;
    private JLabel statusLabel;

    public LoginFrame() {
        setTitle("College Attendance Management System - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 380);
        setLocationRelativeTo(null);
        setResizable(false);
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setBackground(new Color(240, 248, 255));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel titleLabel = new JLabel("College Attendance Management");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(new Color(25, 25, 112));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        mainPanel.add(titleLabel, gbc);

        // Subtitle
        JLabel subtitleLabel = new JLabel("Manage Classes, Branches & Attendance");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitleLabel.setForeground(new Color(100, 100, 100));
        gbc.gridy = 1;
        mainPanel.add(subtitleLabel, gbc);

        // Info label
        JLabel infoLabel = new JLabel("Role-Based Access Control: Admin | Faculty | Student");
        infoLabel.setFont(new Font("Arial", Font.PLAIN, 10));
        infoLabel.setForeground(new Color(150, 150, 150));
        gbc.gridy = 2;
        mainPanel.add(infoLabel, gbc);

        // Role label
        gbc.gridwidth = 1;
        gbc.gridy = 3;
        JLabel roleLabel = new JLabel("Select Role:");
        roleLabel.setFont(new Font("Arial", Font.BOLD, 12));
        mainPanel.add(roleLabel, gbc);

        // Role combo box
        String[] roles = {"Admin", "Faculty", "Student"};
        roleCombo = new JComboBox<>(roles);
        roleCombo.setFont(new Font("Arial", Font.PLAIN, 12));
        gbc.gridx = 1;
        mainPanel.add(roleCombo, gbc);

        // Username label
        gbc.gridx = 0;
        gbc.gridy = 4;
        JLabel userLabel = new JLabel("Username/ID:");
        userLabel.setFont(new Font("Arial", Font.BOLD, 12));
        mainPanel.add(userLabel, gbc);

        // Username field
        gbc.gridx = 1;
        userField = new JTextField(15);
        userField.setFont(new Font("Arial", Font.PLAIN, 12));
        mainPanel.add(userField, gbc);

        // Password label
        gbc.gridx = 0;
        gbc.gridy = 5;
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 12));
        mainPanel.add(passwordLabel, gbc);

        // Password field
        gbc.gridx = 1;
        passwordField = new JPasswordField(15);
        passwordField.setFont(new Font("Arial", Font.PLAIN, 12));
        mainPanel.add(passwordField, gbc);

        // Status label
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        statusLabel = new JLabel("");
        statusLabel.setForeground(Color.RED);
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        mainPanel.add(statusLabel, gbc);

        // Login button
        gbc.gridy = 7;
        loginButton = new JButton("Login");
        loginButton.setFont(new Font("Arial", Font.BOLD, 12));
        loginButton.setBackground(new Color(34, 139, 34));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setPreferredSize(new Dimension(200, 35));
        loginButton.addActionListener(new LoginActionListener());
        mainPanel.add(loginButton, gbc);

        // Exit button
        gbc.gridy = 8;
        exitButton = new JButton("Exit");
        exitButton.setFont(new Font("Arial", Font.BOLD, 12));
        exitButton.setBackground(new Color(220, 20, 60));
        exitButton.setForeground(Color.WHITE);
        exitButton.setFocusPainted(false);
        exitButton.setPreferredSize(new Dimension(200, 35));
        exitButton.addActionListener(e -> System.exit(0));
        mainPanel.add(exitButton, gbc);

        add(mainPanel);
        setVisible(true);
    }

    private class LoginActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String username = userField.getText().trim();
            String password = new String(passwordField.getPassword());
            String role = (String) roleCombo.getSelectedItem();

            if (username.isEmpty() || password.isEmpty()) {
                statusLabel.setText("Please fill in all fields!");
                return;
            }

            int userId = authenticateUser(username, password, role);
            if (userId > 0) {
                // Set the current user in AccessControl
                AccessControl.setCurrentUser(role.toUpperCase(), userId, username);
                openDashboard(role, username);
            } else {
                statusLabel.setText("Invalid credentials!");
                passwordField.setText("");
            }
        }
    }

    private int authenticateUser(String username, String password, String role) {
        try {
            Connection conn = DBConnection.getConnection();
            String query = "";

            if (role.equals("Admin")) {
                query = "SELECT id FROM admin WHERE admin_id='" + username + "' AND password='" + password + "'";
            } else if (role.equals("Faculty")) {
                query = "SELECT id FROM faculty WHERE emp_id='" + username + "' AND password='" + password + "'";
            } else if (role.equals("Student")) {
                query = "SELECT id FROM student WHERE roll_number='" + username + "' AND password='" + password + "'";
            }

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            if (rs.next()) {
                int userId = rs.getInt("id");
                rs.close();
                stmt.close();
                return userId;
            }
            rs.close();
            stmt.close();
            return -1;
        } catch (Exception ex) {
            ex.printStackTrace();
            statusLabel.setText("Database error!");
            return -1;
        }
    }

    private void openDashboard(String role, String username) {
        this.dispose();
        if (role.equals("Admin")) {
            new AdminDashboard(username);
        } else if (role.equals("Faculty")) {
            new FacultyDashboard(username);
        } else if (role.equals("Student")) {
            new StudentDashboard(username);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame());
    }
}
