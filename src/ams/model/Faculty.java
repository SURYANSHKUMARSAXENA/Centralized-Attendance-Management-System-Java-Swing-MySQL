package ams.model;

public class Faculty {
    private int id;
    private String empId;
    private String name;
    private String subject;
    private String email;
    private String password;
    private String role;

    public Faculty(int id, String empId, String name, String subject, String email, String password, String role) {
        this.id = id;
        this.empId = empId;
        this.name = name;
        this.subject = subject;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public Faculty() {
        this.role = "FACULTY";
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmpId() {
        return empId;
    }

    public void setEmpId(String empId) {
        this.empId = empId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public boolean hasAccessTo(String resource) {
        // Faculty can access:
        // - MARK_ATTENDANCE (own classes)
        // - VIEW_STUDENTS (own classes)
        // - VIEW_ATTENDANCE (own classes)
        return "MARK_ATTENDANCE".equals(resource) || 
               "VIEW_STUDENTS".equals(resource) || 
               "VIEW_ATTENDANCE".equals(resource);
    }
}
