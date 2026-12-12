package ams.modules.admin;

import ams.db.DBConnection;
import ams.ui.LoginFrame;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class AdminDashboard extends JFrame {
    private String currentAdmin;
    private JTabbedPane tabbedPane;
    private JTable studentTable;
    private JTable facultyTable;
    private JTable attendanceTable;
    private DefaultTableModel studentTableModel;
    private DefaultTableModel facultyTableModel;
    private DefaultTableModel attendanceTableModel;

    public AdminDashboard(String adminId) {
        this.currentAdmin = adminId;
        setTitle("Admin Dashboard - Attendance Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setResizable(true);

        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(52, 152, 219));
        topPanel.setLayout(new BorderLayout());
        
        JLabel adminLabel = new JLabel("Admin: " + adminId);
        adminLabel.setForeground(Color.WHITE);
        adminLabel.setFont(new Font("Arial", Font.BOLD, 14));
        adminLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        topPanel.add(adminLabel, BorderLayout.WEST);

        JButton logoutButton = new JButton("Logout");
        logoutButton.setBackground(new Color(231, 76, 60));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFocusPainted(false);
        logoutButton.addActionListener(e -> logout());
        topPanel.add(logoutButton, BorderLayout.EAST);

        tabbedPane = new JTabbedPane();
        createStudentTab();
        createFacultyTab();
        createAttendanceTab();

        add(topPanel, BorderLayout.NORTH);
        add(tabbedPane, BorderLayout.CENTER);
        setVisible(true);
    }

    private void createStudentTab() {
        JPanel panel = new JPanel(new BorderLayout());
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(240, 240, 240));
        
        JButton addButton = new JButton("Add Student");
        JButton updateButton = new JButton("Update Student");
        JButton deleteButton = new JButton("Delete Student");
        JButton refreshButton = new JButton("Refresh");

        addButton.addActionListener(e -> new AddStudentFrame((DefaultTableModel) studentTable.getModel()));
        updateButton.addActionListener(e -> updateStudent());
        deleteButton.addActionListener(e -> deleteStudent());
        refreshButton.addActionListener(e -> loadStudents());

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);

        studentTableModel = new DefaultTableModel(new String[]{"ID", "Roll Number", "Name", "Class", "Email"}, 0);
        studentTable = new JTable(studentTableModel);
        studentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(studentTable);

        panel.add(buttonPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        loadStudents();
        tabbedPane.addTab("Manage Students", panel);
    }

    private void createFacultyTab() {
        JPanel panel = new JPanel(new BorderLayout());
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(240, 240, 240));
        
        JButton addButton = new JButton("Add Faculty");
        JButton updateButton = new JButton("Update Faculty");
        JButton deleteButton = new JButton("Delete Faculty");
        JButton refreshButton = new JButton("Refresh");

        addButton.addActionListener(e -> new AddFacultyFrame((DefaultTableModel) facultyTable.getModel()));
        updateButton.addActionListener(e -> updateFaculty());
        deleteButton.addActionListener(e -> deleteFaculty());
        refreshButton.addActionListener(e -> loadFaculty());

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);

        facultyTableModel = new DefaultTableModel(new String[]{"ID", "Employee ID", "Name", "Subject", "Email"}, 0);
        facultyTable = new JTable(facultyTableModel);
        facultyTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(facultyTable);

        panel.add(buttonPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        loadFaculty();
        tabbedPane.addTab("Manage Faculty", panel);
    }

    private void createAttendanceTab() {
        JPanel panel = new JPanel(new BorderLayout());
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(240, 240, 240));
        
        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> loadAttendance());

        buttonPanel.add(refreshButton);

        attendanceTableModel = new DefaultTableModel(new String[]{"ID", "Roll Number", "Class", "Date", "Status"}, 0);
        attendanceTable = new JTable(attendanceTableModel);

        JScrollPane scrollPane = new JScrollPane(attendanceTable);

        panel.add(buttonPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        loadAttendance();
        tabbedPane.addTab("View Attendance", panel);
    }

    private void loadStudents() {
        studentTableModel.setRowCount(0);
        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(
                "SELECT s.id, s.roll_number, s.name, c.class_name, s.email " +
                "FROM student s " +
                "JOIN class c ON s.class_id = c.id " +
                "ORDER BY s.roll_number");

            while (rs.next()) {
                Object[] row = {
                    rs.getInt("s.id"),
                    rs.getString("s.roll_number"),
                    rs.getString("s.name"),
                    rs.getString("c.class_name"),
                    rs.getString("s.email")
                };
                studentTableModel.addRow(row);
            }
            rs.close();
            stmt.close();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading students: " + ex.getMessage());
        }
    }

    private void loadFaculty() {
        facultyTableModel.setRowCount(0);
        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM faculty");

            while (rs.next()) {
                Object[] row = {
                    rs.getInt("id"),
                    rs.getString("emp_id"),
                    rs.getString("name"),
                    rs.getString("subject"),
                    rs.getString("email")
                };
                facultyTableModel.addRow(row);
            }
            rs.close();
            stmt.close();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading faculty!");
        }
    }

    private void loadAttendance() {
        attendanceTableModel.setRowCount(0);
        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(
                "SELECT a.id, s.roll_number, c.class_name, a.attendance_date, a.status " +
                "FROM attendance a " +
                "JOIN student s ON a.student_id = s.id " +
                "JOIN class c ON a.class_id = c.id " +
                "ORDER BY a.attendance_date DESC LIMIT 100");

            while (rs.next()) {
                Object[] row = {
                    rs.getInt("a.id"),
                    rs.getString("s.roll_number"),
                    rs.getString("c.class_name"),
                    rs.getDate("a.attendance_date"),
                    rs.getString("a.status")
                };
                attendanceTableModel.addRow(row);
            }
            rs.close();
            stmt.close();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading attendance: " + ex.getMessage());
        }
    }

    private void updateStudent() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a student to update!");
            return;
        }
        
        try {
            int studentId = (int) studentTableModel.getValueAt(selectedRow, 0);
            String rollNumber = (String) studentTableModel.getValueAt(selectedRow, 1);
            String name = (String) studentTableModel.getValueAt(selectedRow, 2);
            String className = (String) studentTableModel.getValueAt(selectedRow, 3);
            String email = (String) studentTableModel.getValueAt(selectedRow, 4);
            
            // Get current class ID from database
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT class_id FROM student WHERE id=" + studentId);
            int classId = 0;
            if (rs.next()) {
                classId = rs.getInt("class_id");
            }
            rs.close();
            stmt.close();
            
            new EditStudentFrame(studentId, classId, rollNumber, name, className, email, studentTableModel);
            loadStudents();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error opening edit dialog: " + ex.getMessage());
        }
    }

    private void deleteStudent() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a student to delete!");
            return;
        }
        int id = (int) studentTableModel.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this student?");
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                Connection conn = DBConnection.getConnection();
                Statement stmt = conn.createStatement();
                stmt.executeUpdate("DELETE FROM student WHERE id=" + id);
                stmt.close();
                loadStudents();
                JOptionPane.showMessageDialog(this, "Student deleted successfully!");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error deleting student!");
            }
        }
    }

    private void updateFaculty() {
        int selectedRow = facultyTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a faculty to update!");
            return;
        }
        
        try {
            int facultyId = (int) facultyTableModel.getValueAt(selectedRow, 0);
            String empId = (String) facultyTableModel.getValueAt(selectedRow, 1);
            String name = (String) facultyTableModel.getValueAt(selectedRow, 2);
            String subject = (String) facultyTableModel.getValueAt(selectedRow, 3);
            String email = (String) facultyTableModel.getValueAt(selectedRow, 4);
            
            new EditFacultyFrame(facultyId, empId, name, subject, email, facultyTableModel);
            loadFaculty();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error opening edit dialog: " + ex.getMessage());
        }
    }

    private void deleteFaculty() {
        int selectedRow = facultyTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a faculty to delete!");
            return;
        }
        int id = (int) facultyTableModel.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this faculty?");
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                Connection conn = DBConnection.getConnection();
                Statement stmt = conn.createStatement();
                stmt.executeUpdate("DELETE FROM faculty WHERE id=" + id);
                stmt.close();
                loadFaculty();
                JOptionPane.showMessageDialog(this, "Faculty deleted successfully!");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error deleting faculty!");
            }
        }
    }

    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?");
        if (confirm == JOptionPane.YES_OPTION) {
            this.dispose();
            new LoginFrame();
        }
    }
}
