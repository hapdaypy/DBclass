package porsche.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import porsche.db.DBConnection;
import porsche.model.User;

public class UserDAO {

    public User findByLoginIdAndPassword(String loginId, String password) throws SQLException {
        String sql = ""
                + "SELECT user_id, login_id, password, user_name, role, phone, email, hire_date, is_active, created_at "
                + "FROM users "
                + "WHERE login_id = ? AND password = ? AND is_active = TRUE";

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, loginId);
            pstmt.setString(2, password);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapUser(rs);
                }
            }
        }

        return null;
    }

    public List<User> findSampleLoginUsers() throws SQLException {
        String sql = ""
                + "SELECT user_id, login_id, password, user_name, role, phone, email, hire_date, is_active, created_at "
                + "FROM users "
                + "WHERE login_id IN ('admin', 'user1', 'user2', 'user3') "
                + "ORDER BY CASE login_id "
                + "  WHEN 'admin' THEN 1 "
                + "  WHEN 'user1' THEN 2 "
                + "  WHEN 'user2' THEN 3 "
                + "  WHEN 'user3' THEN 4 "
                + "  ELSE 5 "
                + "END";

        List<User> users = new ArrayList<User>();

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql);
                ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                users.add(mapUser(rs));
            }
        }

        return users;
    }

    private User mapUser(ResultSet rs) throws SQLException {
        User user = new User();
        Date hireDate = rs.getDate("hire_date");
        Timestamp createdAt = rs.getTimestamp("created_at");

        user.setUserId(rs.getInt("user_id"));
        user.setLoginId(rs.getString("login_id"));
        user.setPassword(rs.getString("password"));
        user.setUserName(rs.getString("user_name"));
        user.setRole(rs.getString("role"));
        user.setPhone(rs.getString("phone"));
        user.setEmail(rs.getString("email"));
        user.setHireDate(hireDate == null ? null : hireDate.toLocalDate());
        user.setActive(rs.getBoolean("is_active"));
        user.setCreatedAt(createdAt == null ? null : createdAt.toLocalDateTime());

        return user;
    }
}
