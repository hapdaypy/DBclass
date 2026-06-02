package porsche.dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

import porsche.db.DBConnection;

public class SaleDAO {

    public int insertSaleAndMarkSold(int vehicleId, int customerId, int salesmanId, LocalDate saleDate,
            BigDecimal salePrice, String paymentMethod, BigDecimal discountAmount, LocalDate deliveryDate,
            String saleMemo) throws SQLException {
        String customerCheckSql = "SELECT COUNT(*) FROM customers WHERE customer_id = ? AND salesman_id = ?";
        String vehicleCheckSql = "SELECT stock_status FROM inventory_vehicles WHERE vehicle_id = ? FOR UPDATE";
        String insertSaleSql = ""
                + "INSERT INTO sales "
                + "(vehicle_id, customer_id, salesman_id, sale_date, sale_price, payment_method, discount_amount, "
                + " delivery_date, sale_memo) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        String updateVehicleSql = "UPDATE inventory_vehicles SET stock_status = 'SOLD' WHERE vehicle_id = ?";

        try (Connection conn = DBConnection.getSalesmanConnection()) {
            conn.setAutoCommit(false);

            try {
                if (!isOwnCustomer(conn, customerCheckSql, customerId, salesmanId)) {
                    throw new SQLException("본인 담당 고객에게만 판매 등록할 수 있습니다.");
                }

                if (!isAvailableVehicle(conn, vehicleCheckSql, vehicleId)) {
                    throw new SQLException("판매 가능한 차량만 판매 등록할 수 있습니다.");
                }

                try (PreparedStatement pstmt = conn.prepareStatement(insertSaleSql)) {
                    pstmt.setInt(1, vehicleId);
                    pstmt.setInt(2, customerId);
                    pstmt.setInt(3, salesmanId);
                    pstmt.setDate(4, Date.valueOf(saleDate));
                    pstmt.setBigDecimal(5, salePrice);
                    pstmt.setString(6, paymentMethod);
                    pstmt.setBigDecimal(7, discountAmount);
                    pstmt.setDate(8, deliveryDate == null ? null : Date.valueOf(deliveryDate));
                    pstmt.setString(9, saleMemo);
                    pstmt.executeUpdate();
                }

                try (PreparedStatement pstmt = conn.prepareStatement(updateVehicleSql)) {
                    pstmt.setInt(1, vehicleId);
                    pstmt.executeUpdate();
                }

                conn.commit();
                return 1;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    public int updateOwnCustomer(int customerId, int salesmanId, String phone, String email, String address,
            LocalDate birthDate, String gender, String memo) throws SQLException {
        String sql = ""
                + "UPDATE customers "
                + "SET phone = ?, email = ?, address = ?, birth_date = ?, gender = ?, memo = ? "
                + "WHERE customer_id = ? AND salesman_id = ?";

        try (Connection conn = DBConnection.getSalesmanConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, phone);
            pstmt.setString(2, email);
            pstmt.setString(3, address);
            pstmt.setDate(4, birthDate == null ? null : Date.valueOf(birthDate));
            pstmt.setString(5, gender);
            pstmt.setString(6, memo);
            pstmt.setInt(7, customerId);
            pstmt.setInt(8, salesmanId);
            return pstmt.executeUpdate();
        }
    }

    private boolean isOwnCustomer(Connection conn, String sql, int customerId, int salesmanId) throws SQLException {
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, customerId);
            pstmt.setInt(2, salesmanId);

            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }

    private boolean isAvailableVehicle(Connection conn, String sql, int vehicleId) throws SQLException {
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, vehicleId);

            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next() && "AVAILABLE".equals(rs.getString("stock_status"));
            }
        }
    }
}
