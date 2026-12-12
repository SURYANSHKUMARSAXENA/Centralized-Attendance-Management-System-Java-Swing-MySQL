package ams.model;

public class Branch {
    private int id;
    private String branchCode;
    private String branchName;
    private String departmentHead;

    public Branch(int id, String branchCode, String branchName, String departmentHead) {
        this.id = id;
        this.branchCode = branchCode;
        this.branchName = branchName;
        this.departmentHead = departmentHead;
    }

    public Branch() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getBranchCode() {
        return branchCode;
    }

    public void setBranchCode(String branchCode) {
        this.branchCode = branchCode;
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public String getDepartmentHead() {
        return departmentHead;
    }

    public void setDepartmentHead(String departmentHead) {
        this.departmentHead = departmentHead;
    }

    @Override
    public String toString() {
        return branchCode + " - " + branchName;
    }
}
