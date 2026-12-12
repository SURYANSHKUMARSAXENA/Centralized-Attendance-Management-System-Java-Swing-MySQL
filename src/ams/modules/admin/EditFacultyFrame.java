package ams.modules.admin;

import ams.db.DBConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.Statement;

public class EditFacultyFrame extends JFrame {
    private int facultyId;
    private JTextField empIdField;
    private JTextField nameField;
    private JTextField subjectField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private DefaultTableModel tableModel;

    public EditFacultyFrame(int facultyId, String empId, String name, String subject, 
                            String email, DefaultTableModel tableModel) {
        this.facultyId = facultyId;
        this.tableModel = tableModel;
        
        setTitle("Edit Faculty");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(450, 380);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(240, 248, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Employee ID
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel empIdLabel = new JLabel("Employee ID:");
        empIdLabel.setFont(new Font("Arial", Font.BOLD, 11));
        panel.add(empIdLabel, gbc);
        gbc.gridx = 1;
        empIdField = new JTextField(15);
        empIdField.setText(empId);
        panel.add(empIdField, gbc);

        // Name
        gbc.gridx = 0;
        gbc.gridy = 1;
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setFont(new Font("Arial", Font.BOLD, 11));
        panel.add(nameLabel, gbc);
        gbc.gridx = 1;
        nameField = new JTextField(15);
        nameField.setText(name);
        panel.add(nameField, gbc);

        // Subject
        gbc.gridx = 0;
        gbc.gridy = 2;
        JLabel subjectLabel = new JLabel("Subject:");
        subjectLabel.setFont(new Font("Arial", Font.BOLD, 11));
        panel.add(subjectLabel, gbc);
        gbc.gridx = 1;
        subjectField = new JTextField(15);
        subjectField.setText(subject);
        panel.add(subjectField, gbc);

        // Email
        gbc.gridx = 0;
        gbc.gridy = 3;
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Arial", Font.BOLD, 11));
        panel.add(emailLabel, gbc);
        gbc.gridx = 1;
        emailField = new JTextField(15);
        emailField.setText(email);
        panel.add(emailField, gbc);

        // Password
        gbc.gridx = 0;
        gbc.gridy = 4;
        JLabel passLabel = new JLabel("Password (leave blank to keep current):");
        passLabel.setFont(new Font("Arial", Font.BOLD, 10));
        panel.add(passLabel, gbc);
        gbc.gridx = 1;
        passwordField = new JPasswordField(15);
        panel.add(passwordField, gbc);

        // Buttons
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        JPanel buttonPanel = new JPanel();
        JButton updateButton = new JButton("Update");
        updateButton.setBackground(new Color(76, 175, 80));
        updateButton.setForeground(Color.WHITE);
        updateButton.setFont(new Font("Arial", Font.BOLD, 11));
        
        JButton cancelButton = new JButton("Cancel");
        cancelButton.setBackground(new Color(200, 200, 200));
        cancelButton.setFont(new Font("Arial", Font.BOLD, 11));

        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateFaculty();
            }
        });

        cancelButton.addActionListener(e -> dispose());

        buttonPanel.add(updateButton);
        buttonPanel.add(cancelButton);
        panel.add(buttonPanel, gbc);

        add(panel);
        setVisible(true);
    }

    private void updateFaculty() {
        String empId = empIdField.getText().trim();
        String name = nameField.getText().trim();
        String subject = subjectField.getText().trim();
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (empId.isEmpty() || name.isEmpty() || subject.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields!");
            return;
        }

        if (!email.contains("@")) {
            JOptionPane.showMessageDialog(this, "Please enter a valid email address!");
            return;
        }

        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            
            String query;
            if (password.isEmpty()) {
                // Update without changing password
                query = "UPDATE faculty SET emp_id='" + empId + "', name='" + name + 
                        "', subject='" + subject + "', email='" + email + "' WHERE id=" + facultyId;
            } else {
                // Update with password
                query = "UPDATE faculty SET emp_id='" + empId + "', name='" + name + 
                        "', subject='" + subject + "', email='" + email + "', password='" + password + 
                        "' WHERE id=" + facultyId;
            }
            
            stmt.executeUpdate(query);
            stmt.close();
            
            JOptionPane.showMessageDialog(this, "Faculty updated successfully!");
            dispose();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error updating faculty: " + ex.getMessage());
        }
    }
}

