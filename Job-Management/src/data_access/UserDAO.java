package data_access;

import Connection.DatabaseConnection;
import entity.User;
import entity.UserType;
import schema.SQLQueries;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    private Connection getConn() {
        return DatabaseConnection.getInstance().getConnection();
    }

    public List<User> getAllUsers() throws SQLException {
        List<User> list = new ArrayList<>();
        try (PreparedStatement ps = getConn().prepareStatement(SQLQueries.GET_ALL_USERS);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapUser(rs));
        }
        return list;
    }

    public User getUserById(int id) throws SQLException {
        try (PreparedStatement ps = getConn().prepareStatement(SQLQueries.GET_USER_BY_ID)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapUser(rs);
            }
        }
        return null;
    }

    public List<User> searchUsers(String keyword) throws SQLException {
        List<User> list = new ArrayList<>();
        String kw = "%" + keyword + "%";
        try (PreparedStatement ps = getConn().prepareStatement(SQLQueries.SEARCH_USERS)) {
            ps.setString(1, kw);
            ps.setString(2, kw);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapUser(rs));
            }
        }
        return list;
    }

    public boolean insertUser(String email, boolean isActive, String hashedPassword, int userTypeId) throws SQLException {
        try (PreparedStatement ps = getConn().prepareStatement(SQLQueries.INSERT_USER)) {
            ps.setString(1, email);
            ps.setBoolean(2, isActive);
            ps.setString(3, hashedPassword);
            ps.setInt(4, userTypeId);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateUser(int userId, String email, boolean isActive, int userTypeId) throws SQLException {
        try (PreparedStatement ps = getConn().prepareStatement(SQLQueries.UPDATE_USER)) {
            ps.setString(1, email);
            ps.setBoolean(2, isActive);
            ps.setInt(3, userTypeId);
            ps.setInt(4, userId);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updatePassword(int userId, String hashedPassword) throws SQLException {
        try (PreparedStatement ps = getConn().prepareStatement(SQLQueries.UPDATE_USER_PASSWORD)) {
            ps.setString(1, hashedPassword);
            ps.setInt(2, userId);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean toggleUserStatus(int userId) throws SQLException {    // ✅ CẬP NHẬT
        try (PreparedStatement ps = getConn().prepareStatement(SQLQueries.TOGGLE_USER_STATUS)) {
            ps.setInt(1, userId);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteUser(int userId) throws SQLException {
        try (PreparedStatement ps = getConn().prepareStatement(SQLQueries.DELETE_USER)) {
            ps.setInt(1, userId);
            return ps.executeUpdate() > 0;
        }
    }

    public List<UserType> getAllUserTypes() throws SQLException {
        List<UserType> list = new ArrayList<>();
        try (PreparedStatement ps = getConn().prepareStatement(SQLQueries.GET_ALL_USER_TYPES);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new UserType(rs.getInt("userTypeId"), rs.getString("userTypeName")));
            }
        }
        return list;
    }

    // ========== DASHBOARD COUNTS ==========
    public int countTotal() throws SQLException {
        return countQuery(SQLQueries.COUNT_TOTAL_USERS);
    }

    public int countSeekers() throws SQLException {
        return countQuery(SQLQueries.COUNT_JOB_SEEKERS);
    }

    public int countRecruiters() throws SQLException {
        return countQuery(SQLQueries.COUNT_RECRUITERS);
    }

    public int countActiveUsers() throws SQLException {     // ✅ THÊM
        return countQuery(SQLQueries.COUNT_ACTIVE_USERS);
    }

    // ========== HELPER METHODS ==========
    public int countQuery(String sql) throws SQLException {    // ✅ THÊM
        try (PreparedStatement ps = getConn().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    private User mapUser(ResultSet rs) throws SQLException {
        User u = new User();
        u.setUserId(rs.getInt("userId"));
        u.setEmail(rs.getString("email"));
        u.setActive(rs.getBoolean("isActive"));
        u.setUserTypeId(rs.getInt("userTypeId"));
        u.setUserTypeName(rs.getString("userTypeName"));
        Timestamp ts = rs.getTimestamp("registrationDate");
        if (ts != null) u.setRegistrationDate(ts.toLocalDateTime());
        try { u.setPassword(rs.getString("password")); } catch (SQLException ignored) {}
        return u;
    }
}