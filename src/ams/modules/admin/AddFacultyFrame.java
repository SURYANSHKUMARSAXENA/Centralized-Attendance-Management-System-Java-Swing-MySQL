package ams.modules.admin;

import ams.db.DBConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.Statement;

public class AddFacultyFrame extends JFrame {
    private JTextField empIdField;
    private JTextField nameField;
    private JTextField subjectField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private DefaultTableModel tableModel;

    public AddFacultyFrame(DefaultTableModel tableModel) {
        this.tableModel = tableModel;
        setTitle("Add New Faculty");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(400, 350);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(240, 240, 240));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Employee ID
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("Employee ID:"), gbc);
        gbc.gridx = 1;
        empIdField = new JTextField(15);
        panel.add(empIdField, gbc);

        // Name
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        nameField = new JTextField(15);
        panel.add(nameField, gbc);

        // Subject
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Subject:"), gbc);
        gbc.gridx = 1;
        subjectField = new JTextField(15);
        panel.add(subjectField, gbc);

        // Email
        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        emailField = new JTextField(15);
        panel.add(emailField, gbc);

        // Password
        gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1;
        passwordField = new JPasswordField(15);
        panel.add(passwordField, gbc);

        // Buttons
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        JPanel buttonPanel = new JPanel();
        JButton saveButton = new JButton("Save");
        JButton cancelButton = new JButton("Cancel");

        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveFaculty();
            }
        });

        cancelButton.addActionListener(e -> dispose());

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        panel.add(buttonPanel, gbc);

        add(panel);
        setVisible(true);
    }

    private void saveFaculty() {
        String empId = empIdField.getText().trim();
        String name = nameField.getText().trim();
        String subject = subjectField.getText().trim();
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (empId.isEmpty() || name.isEmpty() || subject.isEmpty() || email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields!");
            return;
        }

        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            String query = "INSERT INTO faculty (emp_id, name, subject, email, password) VALUES ('" +
                    empId + "', '" + name + "', '" + subject + "', '" + email + "', '" + password + "')";
            stmt.executeUpdate(query);
            stmt.close();
            JOptionPane.showMessageDialog(this, "Faculty added successfully!");
            dispose();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error adding faculty!");
        }
    }
}
