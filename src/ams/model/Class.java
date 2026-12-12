package ams.model;

public class Class {
    private int id;
    private String className;
    private int branchId;
    private String branchCode;
    private int year;
    private int semester;
    private int capacity;

    public Class(int id, String className, int branchId, String branchCode, int year, int semester, int capacity) {
        this.id = id;
        this.className = className;
        this.branchId = branchId;
        this.branchCode = branchCode;
        this.year = year;
        this.semester = semester;
        this.capacity = capacity;
    }

    public Class() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public int getBranchId() {
        return branchId;
    }

    public void setBranchId(int branchId) {
        this.branchId = branchId;
    }

    public String getBranchCode() {
        return branchCode;
    }

    public void setBranchCode(String branchCode) {
        this.branchCode = branchCode;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return className + " (" + branchCode + " - " + year + "Y-" + semester + "S)";
    }
}
