package ams.model;

public class Student {
    private int id;
    private String rollNumber;
    private String name;
    private int classId;
    private String className;
    private String email;
    private String password;
    private String role;

    public Student(int id, String rollNumber, String name, int classId, String className, String email, String password, String role) {
        this.id = id;
        this.rollNumber = rollNumber;
        this.name = name;
        this.classId = classId;
        this.className = className;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public Student() {
        this.role = "STUDENT";
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getClassId() {
        return classId;
    }

    public void setClassId(int classId) {
        this.classId = classId;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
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
        // Students can only access their own records
        return "OWN_RECORDS".equals(resource);
    }
}
