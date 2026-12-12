package ams.modules.admin;

import ams.db.DBConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class AddStudentFrame extends JFrame {
    private JTextField rollNumberField;
    private JTextField nameField;
    private JComboBox<String> classCombo;
    private JTextField emailField;
    private JPasswordField passwordField;
    private DefaultTableModel tableModel;

    public AddStudentFrame(DefaultTableModel tableModel) {
        this.tableModel = tableModel;
        setTitle("Add New Student");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(450, 380);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(240, 248, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Roll Number
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel rollLabel = new JLabel("Roll Number:");
        rollLabel.setFont(new Font("Arial", Font.BOLD, 11));
        panel.add(rollLabel, gbc);
        gbc.gridx = 1;
        rollNumberField = new JTextField(15);
        panel.add(rollNumberField, gbc);

        // Name
        gbc.gridx = 0;
        gbc.gridy = 1;
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setFont(new Font("Arial", Font.BOLD, 11));
        panel.add(nameLabel, gbc);
        gbc.gridx = 1;
        nameField = new JTextField(15);
        panel.add(nameField, gbc);

        // Class (Dropdown)
        gbc.gridx = 0;
        gbc.gridy = 2;
        JLabel classLabel = new JLabel("Select Class:");
        classLabel.setFont(new Font("Arial", Font.BOLD, 11));
        panel.add(classLabel, gbc);
        gbc.gridx = 1;
        classCombo = new JComboBox<>();
        classCombo.setFont(new Font("Arial", Font.PLAIN, 11));
        loadClasses();
        panel.add(classCombo, gbc);

        // Email
        gbc.gridx = 0;
        gbc.gridy = 3;
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Arial", Font.BOLD, 11));
        panel.add(emailLabel, gbc);
        gbc.gridx = 1;
        emailField = new JTextField(15);
        panel.add(emailField, gbc);

        // Password
        gbc.gridx = 0;
        gbc.gridy = 4;
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Arial", Font.BOLD, 11));
        panel.add(passLabel, gbc);
        gbc.gridx = 1;
        passwordField = new JPasswordField(15);
        panel.add(passwordField, gbc);

        // Buttons
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        JPanel buttonPanel = new JPanel();
        JButton saveButton = new JButton("Save");
        saveButton.setBackground(new Color(76, 175, 80));
        saveButton.setForeground(Color.WHITE);
        saveButton.setFont(new Font("Arial", Font.BOLD, 11));
        
        JButton cancelButton = new JButton("Cancel");
        cancelButton.setBackground(new Color(200, 200, 200));
        cancelButton.setFont(new Font("Arial", Font.BOLD, 11));

        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveStudent();
            }
        });

        cancelButton.addActionListener(e -> dispose());

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        panel.add(buttonPanel, gbc);

        add(panel);
        setVisible(true);
    }

    private void loadClasses() {
        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(
                "SELECT c.id, c.class_name, b.branch_code, c.year, c.semester " +
                "FROM class c " +
                "JOIN branch b ON c.branch_id = b.id " +
                "ORDER BY b.branch_code, c.year, c.semester");

            while (rs.next()) {
                String display = rs.getString("c.class_name") + " (" + 
                                rs.getString("b.branch_code") + "-Y" + 
                                rs.getInt("c.year") + "S" + 
                                rs.getInt("c.semester") + ")";
                classCombo.addItem(rs.getInt("c.id") + "|" + display);
            }
            rs.close();
            stmt.close();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading classes: " + ex.getMessage());
        }
    }

    private void saveStudent() {
        String rollNumber = rollNumberField.getText().trim();
        String name = nameField.getText().trim();
        String classSelection = (String) classCombo.getSelectedItem();
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (rollNumber.isEmpty() || name.isEmpty() || classSelection == null || 
            email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields!");
            return;
        }

        if (!email.contains("@")) {
            JOptionPane.showMessageDialog(this, "Please enter a valid email address!");
            return;
        }

        try {
            int classId = Integer.parseInt(classSelection.split("\\|")[0]);
            
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            String query = "INSERT INTO student (roll_number, name, class_id, email, password) VALUES ('" +
                    rollNumber + "', '" + name + "', " + classId + ", '" + email + "', '" + password + "')";
            stmt.executeUpdate(query);
            stmt.close();
            
            JOptionPane.showMessageDialog(this, "Student added successfully!");
            dispose();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error adding student: " + ex.getMessage());
        }
    }
}
