package ams.modules.student;

import ams.db.DBConnection;
import ams.ui.LoginFrame;
import ams.util.AccessControl;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;

public class StudentDashboard extends JFrame {
    private int currentStudentId;
    private String currentStudentName;
    private JLabel rollNumberLabel;
    private JLabel nameLabel;
    private JLabel emailLabel;
    private JLabel classLabel;
    private JLabel presentLabel;
    private JLabel absentLabel;
    private JLabel leaveLabel;
    private JTable attendanceTable;
    private DefaultTableModel tableModel;

    public StudentDashboard(String rollNumber) {
        setTitle("Student Portal - College Attendance Management");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(950, 700);
        setLocationRelativeTo(null);
        setResizable(true);

        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(25, 118, 210));
        topPanel.setLayout(new BorderLayout());
        
        JLabel studentLabel = new JLabel("Student Attendance Portal - " + rollNumber);
        studentLabel.setForeground(Color.WHITE);
        studentLabel.setFont(new Font("Arial", Font.BOLD, 16));
        studentLabel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 10));
        topPanel.add(studentLabel, BorderLayout.WEST);

        JButton logoutButton = new JButton("Logout");
        logoutButton.setBackground(new Color(229, 57, 53));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFocusPainted(false);
        logoutButton.setFont(new Font("Arial", Font.BOLD, 11));
        logoutButton.addActionListener(e -> logout());
        logoutButton.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        topPanel.add(logoutButton, BorderLayout.EAST);

        JPanel mainPanel = new JPanel(new BorderLayout());

        JPanel profilePanel = createProfilePanel();
        mainPanel.add(profilePanel, BorderLayout.NORTH);

        JPanel statsPanel = createStatsPanel();
        mainPanel.add(statsPanel, BorderLayout.CENTER);

        loadStudentData(rollNumber);

        add(topPanel, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    private JPanel createProfilePanel() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(240, 248, 255));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.setLayout(new GridLayout(2, 4, 20, 20));

        rollNumberLabel = createStyledLabel();
        nameLabel = createStyledLabel();
        emailLabel = createStyledLabel();
        classLabel = createStyledLabel();

        panel.add(createLabelWithValue("Roll Number:", rollNumberLabel));
        panel.add(createLabelWithValue("Name:", nameLabel));
        panel.add(createLabelWithValue("Class:", classLabel));
        panel.add(createLabelWithValue("Email:", emailLabel));

        return panel;
    }

    private JPanel createLabelWithValue(String title, JLabel valueLabel) {
        JPanel p = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 11));
        titleLabel.setForeground(new Color(50, 50, 50));
        p.add(titleLabel, BorderLayout.NORTH);
        p.add(valueLabel, BorderLayout.CENTER);
        p.setBackground(new Color(240, 248, 255));
        return p;
    }

    private JLabel createStyledLabel() {
        JLabel label = new JLabel();
        label.setFont(new Font("Arial", Font.PLAIN, 13));
        label.setForeground(new Color(25, 25, 112));
        return label;
    }

    private JPanel createStatsPanel() {
        JPanel mainStatsPanel = new JPanel(new BorderLayout());

        JPanel statsPanel = new JPanel();
        statsPanel.setBackground(new Color(245, 245, 250));
        statsPanel.setBorder(BorderFactory.createTitledBorder("Attendance Summary"));
        statsPanel.setLayout(new GridLayout(1, 3, 20, 20));
        statsPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        presentLabel = new JLabel("Present: 0", SwingConstants.CENTER);
        presentLabel.setFont(new Font("Arial", Font.BOLD, 18));
        presentLabel.setForeground(new Color(76, 175, 80));

        absentLabel = new JLabel("Absent: 0", SwingConstants.CENTER);
        absentLabel.setFont(new Font("Arial", Font.BOLD, 18));
        absentLabel.setForeground(new Color(244, 67, 54));

        leaveLabel = new JLabel("Leave: 0", SwingConstants.CENTER);
        leaveLabel.setFont(new Font("Arial", Font.BOLD, 18));
        leaveLabel.setForeground(new Color(255, 152, 0));

        statsPanel.add(presentLabel);
        statsPanel.add(absentLabel);
        statsPanel.add(leaveLabel);

        mainStatsPanel.add(statsPanel, BorderLayout.NORTH);

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createTitledBorder("Your Attendance Records (This Class Only)"));
        tablePanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        tableModel = new DefaultTableModel(new String[]{"Date", "Status", "Faculty", "Class"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        attendanceTable = new JTable(tableModel);
        attendanceTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        attendanceTable.setFont(new Font("Arial", Font.PLAIN, 12));
        attendanceTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        JScrollPane scrollPane = new JScrollPane(attendanceTable);

        tablePanel.add(scrollPane, BorderLayout.CENTER);
        mainStatsPanel.add(tablePanel, BorderLayout.CENTER);

        return mainStatsPanel;
    }

    private void loadStudentData(String rollNumber) {
        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT s.id, s.roll_number, s.name, s.email, s.class_id, c.class_name FROM student s " +
                    "JOIN class c ON s.class_id = c.id WHERE s.roll_number='" + rollNumber + "'");

            if (rs.next()) {
                currentStudentId = rs.getInt("s.id");
                currentStudentName = rs.getString("s.name");
                rollNumberLabel.setText(rs.getString("s.roll_number"));
                nameLabel.setText(rs.getString("s.name"));
                classLabel.setText(rs.getString("c.class_name"));
                emailLabel.setText(rs.getString("s.email"));
            }
            rs.close();
            stmt.close();

            // Load attendance records - ONLY FOR THIS STUDENT
            if (currentStudentId != -1) {
                loadAttendanceRecords(currentStudentId);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading student data: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private void loadAttendanceRecords(int studentId) {
        tableModel.setRowCount(0);
        int presentCount = 0, absentCount = 0, leaveCount = 0;

        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            // Students can ONLY see their own attendance - role-based restriction
            String query = "SELECT a.id, a.attendance_date, a.status, f.name as faculty_name, c.class_name FROM attendance a " +
                    "JOIN class c ON a.class_id = c.id " +
                    "LEFT JOIN faculty f ON a.faculty_id = f.id " +
                    "WHERE a.student_id=" + studentId + " " +
                    "ORDER BY a.attendance_date DESC";
            
            ResultSet rs = stmt.executeQuery(query);
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

            while (rs.next()) {
                Object[] row = {
                    dateFormat.format(rs.getDate("a.attendance_date")),
                    rs.getString("a.status"),
                    rs.getString("faculty_name") != null ? rs.getString("faculty_name") : "N/A",
                    rs.getString("c.class_name")
                };
                tableModel.addRow(row);

                String status = rs.getString("a.status");
                if (status.equals("Present")) presentCount++;
                else if (status.equals("Absent")) absentCount++;
                else if (status.equals("Leave")) leaveCount++;
            }
            rs.close();
            stmt.close();

            presentLabel.setText("Present: " + presentCount);
            absentLabel.setText("Absent: " + absentCount);
            leaveLabel.setText("Leave: " + leaveCount);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading attendance: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?");
        if (confirm == JOptionPane.YES_OPTION) {
            AccessControl.clearSession();
            this.dispose();
            new LoginFrame();
        }
    }
}
