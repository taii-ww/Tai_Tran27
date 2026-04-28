package entity;

import java.time.LocalDateTime;

/**
 * Entity ánh xạ bảng users
 */
public class User {
    private int userId;
    private String email;
    private boolean isActive;
    private String password;
    private LocalDateTime registrationDate;
    private int userTypeId;
    private String userTypeName; // JOIN từ users_type

    public User() {}

    public User(int userId, String email, boolean isActive, String password,
                LocalDateTime registrationDate, int userTypeId, String userTypeName) {
        this.userId = userId;
        this.email = email;
        this.isActive = isActive;
        this.password = password;
        this.registrationDate = registrationDate;
        this.userTypeId = userTypeId;
        this.userTypeName = userTypeName;
    }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public LocalDateTime getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(LocalDateTime registrationDate) { this.registrationDate = registrationDate; }

    public int getUserTypeId() { return userTypeId; }
    public void setUserTypeId(int userTypeId) { this.userTypeId = userTypeId; }

    public String getUserTypeName() { return userTypeName; }
    public void setUserTypeName(String userTypeName) { this.userTypeName = userTypeName; }

    @Override
    public String toString() {
        return "User{userId=" + userId + ", email='" + email + "', isActive=" + isActive + "}";
    }
}