package business_logic;

import data_access.UserDAO;
import entity.User;
import entity.UserType;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.SQLException;
import java.util.List;

public class UserService {
    private UserDAO userDAO = new UserDAO();

    public List<User> getAllUsers() throws SQLException {
        return userDAO.getAllUsers();
    }

    public User getUserById(int id) throws SQLException {
        return userDAO.getUserById(id);
    }

    public List<User> searchUsers(String keyword) throws SQLException {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllUsers();
        }
        return userDAO.searchUsers(keyword.trim());
    }

    public boolean addUser(String email, String password, int userTypeId) throws SQLException {
        if (!isValidEmail(email)) {
            throw new IllegalArgumentException("Email không hợp lệ");
        }
        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());
        return userDAO.insertUser(email, true, hashedPassword, userTypeId);
    }

    public boolean updateUser(int userId, String email, boolean isActive, int userTypeId) throws SQLException {
        if (!isValidEmail(email)) {
            throw new IllegalArgumentException("Email không hợp lệ");
        }
        return userDAO.updateUser(userId, email, isActive, userTypeId);
    }

    public boolean updatePassword(int userId, String newPassword) throws SQLException {
        if (newPassword == null || newPassword.length() < 6) {
            throw new IllegalArgumentException("Mật khẩu phải có ít nhất 6 ký tự");
        }
        String hashedPassword = BCrypt.hashpw(newPassword, BCrypt.gensalt());
        return userDAO.updatePassword(userId, hashedPassword);
    }

    public boolean toggleUserStatus(int userId) throws SQLException {
        return userDAO.toggleUserStatus(userId);
    }

    public boolean deleteUser(int userId) throws SQLException {
        return userDAO.deleteUser(userId);
    }

    public List<UserType> getAllUserTypes() throws SQLException {
        return userDAO.getAllUserTypes();
    }

    public int countTotal() throws SQLException {
        return userDAO.countTotal();
    }

    public int countSeekers() throws SQLException {
        return userDAO.countSeekers();
    }

    public int countRecruiters() throws SQLException {
        return userDAO.countRecruiters();
    }

    private boolean isValidEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }
}