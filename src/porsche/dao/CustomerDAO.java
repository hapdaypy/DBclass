package porsche.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;

import porsche.db.DBConnection;

public class CustomerDAO {

    public int insert(int salesmanId, String customerName, String phone, String email, String address,
            LocalDate birthDate, String gender, String memo) throws SQLException {
        String sql = ""
                + "INSERT INTO customers "
                + "(salesman_id, customer_name, phone, email, address, birth_date, gender, memo) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, salesmanId);
            pstmt.setString(2, customerName);
            pstmt.setString(3, phone);
            pstmt.setString(4, email);
            pstmt.setString(5, address);
            pstmt.setDate(6, birthDate == null ? null : Date.valueOf(birthDate));
            pstmt.setString(7, gender);
            pstmt.setString(8, memo);
            return pstmt.executeUpdate();
        }
    }

    public int update(int customerId, int salesmanId, String customerName, String phone, String email, String address,
            LocalDate birthDate, String gender, String memo) throws SQLException {
        String sql = ""
                + "UPDATE customers "
                + "SET salesman_id = ?, customer_name = ?, phone = ?, email = ?, address = ?, "
                + "    birth_date = ?, gender = ?, memo = ? "
                + "WHERE customer_id = ?";

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, salesmanId);
            pstmt.setString(2, customerName);
            pstmt.setString(3, phone);
            pstmt.setString(4, email);
            pstmt.setString(5, address);
            pstmt.setDate(6, birthDate == null ? null : Date.valueOf(birthDate));
            pstmt.setString(7, gender);
            pstmt.setString(8, memo);
            pstmt.setInt(9, customerId);
            return pstmt.executeUpdate();
        }
    }
}
