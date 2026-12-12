package ams.modules.faculty;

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
import java.util.Date;

public class FacultyDashboard extends JFrame {
    private int currentFacultyId;
    private JTable attendanceTable;
    private DefaultTableModel tableModel;
    private JComboBox<String> classCombo;
    private JComboBox<String> studentCombo;
    private JComboBox<String> statusCombo;

    public FacultyDashboard(String empId) {
        setTitle("Faculty Portal - College Attendance Management");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setResizable(true);

        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(56, 142, 60));
        topPanel.setLayout(new BorderLayout());
        
        JLabel facultyLabel = new JLabel("Faculty Portal - Mark Attendance (Only Your Assigned Classes)");
        facultyLabel.setForeground(Color.WHITE);
        facultyLabel.setFont(new Font("Arial", Font.BOLD, 16));
        facultyLabel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 10));
        topPanel.add(facultyLabel, BorderLayout.WEST);

        JButton logoutButton = new JButton("Logout");
        logoutButton.setBackground(new Color(229, 57, 53));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFocusPainted(false);
        logoutButton.setFont(new Font("Arial", Font.BOLD, 11));
        logoutButton.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        logoutButton.addActionListener(e -> logout());
        topPanel.add(logoutButton, BorderLayout.EAST);

        JPanel mainPanel = new JPanel(new BorderLayout());
        
        JPanel inputPanel = createInputPanel();
        mainPanel.add(inputPanel, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(
            new String[]{"Roll Number", "Student Name", "Class", "Date", "Status", "Marked By"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        attendanceTable = new JTable(tableModel);
        attendanceTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        attendanceTable.setFont(new Font("Arial", Font.PLAIN, 11));
        attendanceTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        JScrollPane scrollPane = new JScrollPane(attendanceTable);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        loadFacultyData(empId);
        loadAssignedClasses();

        add(topPanel, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    private void loadFacultyData(String empId) {
        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT id FROM faculty WHERE emp_id='" + empId + "'");
            
            if (rs.next()) {
                currentFacultyId = rs.getInt("id");
            }
            rs.close();
            stmt.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private JPanel createInputPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(240, 248, 255));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.setLayout(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Mark Attendance"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel classLabel = new JLabel("Select Your Class:");
        classLabel.setFont(new Font("Arial", Font.BOLD, 12));
        panel.add(classLabel, gbc);
        
        gbc.gridx = 1;
        classCombo = new JComboBox<>();
        classCombo.setFont(new Font("Arial", Font.PLAIN, 11));
        classCombo.addActionListener(e -> loadStudentsForClass());
        panel.add(classCombo, gbc);

        gbc.gridx = 2;
        JLabel stdLabel = new JLabel("Select Student:");
        stdLabel.setFont(new Font("Arial", Font.BOLD, 12));
        panel.add(stdLabel, gbc);
        
        gbc.gridx = 3;
        studentCombo = new JComboBox<>();
        studentCombo.setFont(new Font("Arial", Font.PLAIN, 11));
        panel.add(studentCombo, gbc);

        gbc.gridx = 4;
        JLabel statusLabel = new JLabel("Status:");
        statusLabel.setFont(new Font("Arial", Font.BOLD, 12));
        panel.add(statusLabel, gbc);
        
        gbc.gridx = 5;
        statusCombo = new JComboBox<>(new String[]{"Present", "Absent", "Leave"});
        statusCombo.setFont(new Font("Arial", Font.PLAIN, 11));
        panel.add(statusCombo, gbc);

        gbc.gridx = 6;
        JButton markButton = new JButton("Mark");
        markButton.setBackground(new Color(76, 175, 80));
        markButton.setForeground(Color.WHITE);
        markButton.setFocusPainted(false);
        markButton.setFont(new Font("Arial", Font.BOLD, 11));
        markButton.addActionListener(e -> markAttendance());
        panel.add(markButton, gbc);

        gbc.gridx = 7;
        JButton refreshButton = new JButton("Refresh");
        refreshButton.setBackground(new Color(52, 152, 219));
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setFocusPainted(false);
        refreshButton.setFont(new Font("Arial", Font.BOLD, 11));
        refreshButton.addActionListener(e -> loadAttendanceRecords());
        panel.add(refreshButton, gbc);

        return panel;
    }

    private void loadAssignedClasses() {
        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            // Get ONLY classes assigned to this faculty
            ResultSet rs = stmt.executeQuery(
                "SELECT DISTINCT c.id, c.class_name FROM class c " +
                "JOIN faculty_class fc ON c.id = fc.class_id " +
                "WHERE fc.faculty_id=" + currentFacultyId);

            while (rs.next()) {
                classCombo.addItem(rs.getInt("id") + " - " + rs.getString("class_name"));
            }
            rs.close();
            stmt.close();
            
            if (classCombo.getItemCount() == 0) {
                JOptionPane.showMessageDialog(this, "No classes assigned to you!");
            } else {
                loadStudentsForClass();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void loadStudentsForClass() {
        studentCombo.removeAllItems();
        String classInfo = (String) classCombo.getSelectedItem();
        
        if (classInfo == null) return;

        try {
            int classId = Integer.parseInt(classInfo.split(" - ")[0]);
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(
                "SELECT id, name, roll_number FROM student WHERE class_id=" + classId);

            while (rs.next()) {
                studentCombo.addItem(rs.getInt("id") + " - " + rs.getString("roll_number") + " - " + rs.getString("name"));
            }
            rs.close();
            stmt.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void markAttendance() {
        String studentInfo = (String) studentCombo.getSelectedItem();
        String classInfo = (String) classCombo.getSelectedItem();
        
        if (studentInfo == null || studentInfo.isEmpty() || classInfo == null) {
            JOptionPane.showMessageDialog(this, "Please select student and class!");
            return;
        }

        try {
            int studentId = Integer.parseInt(studentInfo.split(" - ")[0]);
            int classId = Integer.parseInt(classInfo.split(" - ")[0]);
            String status = (String) statusCombo.getSelectedItem();
            String date = new SimpleDateFormat("yyyy-MM-dd").format(new Date());

            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            String query = "INSERT INTO attendance (student_id, class_id, faculty_id, attendance_date, status) VALUES (" +
                    studentId + ", " + classId + ", " + currentFacultyId + ", '" + date + "', '" + status + "')";
            stmt.executeUpdate(query);
            stmt.close();
            JOptionPane.showMessageDialog(this, "Attendance marked successfully!");
            loadAttendanceRecords();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error marking attendance: " + ex.getMessage());
        }
    }

    private void loadAttendanceRecords() {
        tableModel.setRowCount(0);
        String classInfo = (String) classCombo.getSelectedItem();
        
        if (classInfo == null) return;

        try {
            int classId = Integer.parseInt(classInfo.split(" - ")[0]);
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(
                "SELECT s.roll_number, s.name, c.class_name, a.attendance_date, a.status, f.name as faculty_name " +
                "FROM attendance a " +
                "JOIN student s ON a.student_id = s.id " +
                "JOIN class c ON a.class_id = c.id " +
                "LEFT JOIN faculty f ON a.faculty_id = f.id " +
                "WHERE a.class_id=" + classId + " " +
                "ORDER BY a.attendance_date DESC LIMIT 100");

            while (rs.next()) {
                Object[] row = {
                    rs.getString("roll_number"),
                    rs.getString("name"),
                    rs.getString("class_name"),
                    rs.getDate("attendance_date"),
                    rs.getString("status"),
                    rs.getString("faculty_name") != null ? rs.getString("faculty_name") : "N/A"
                };
                tableModel.addRow(row);
            }
            rs.close();
            stmt.close();
        } catch (Exception ex) {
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
