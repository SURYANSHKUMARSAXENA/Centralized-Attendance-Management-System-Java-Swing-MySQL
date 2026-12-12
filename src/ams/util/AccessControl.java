package ams.util;

public class AccessControl {
    
    public enum Role {
        ADMIN, FACULTY, STUDENT
    }
    
    private static String currentUserRole = null;
    private static int currentUserId = -1;
    private static String currentUsername = "";
    
    public static void setCurrentUser(String role, int userId, String username) {
        currentUserRole = role;
        currentUserId = userId;
        currentUsername = username;
    }
    
    public static boolean isAdmin() {
        return "ADMIN".equals(currentUserRole);
    }
    
    public static boolean isFaculty() {
        return "FACULTY".equals(currentUserRole);
    }
    
    public static boolean isStudent() {
        return "STUDENT".equals(currentUserRole);
    }
    
    public static String getCurrentRole() {
        return currentUserRole;
    }
    
    public static int getCurrentUserId() {
        return currentUserId;
    }
    
    public static String getCurrentUsername() {
        return currentUsername;
    }
    
    public static void clearSession() {
        currentUserRole = null;
        currentUserId = -1;
        currentUsername = "";
    }
    
    // Permission checking methods
    public static boolean canManageStudents() {
        return isAdmin();
    }
    
    public static boolean canManageFaculty() {
        return isAdmin();
    }
    
    public static boolean canManageBranches() {
        return isAdmin();
    }
    
    public static boolean canManageClasses() {
        return isAdmin();
    }
    
    public static boolean canMarkAttendance() {
        return isFaculty();
    }
    
    public static boolean canViewAllAttendance() {
        return isAdmin();
    }
    
    public static boolean canViewOwnAttendance() {
        return isStudent() || isFaculty();
    }
}
