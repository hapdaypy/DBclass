package porsche.dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;

import porsche.db.DBConnection;

public class InventoryVehicleDAO {

    public int insert(int importId, String stockNumber, String location, BigDecimal listedPrice, int mileage,
            String stockStatus, LocalDate registeredDate) throws SQLException {
        String sql = ""
                + "INSERT INTO inventory_vehicles "
                + "(import_id, stock_number, location, listed_price, mileage, stock_status, registered_date) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, importId);
            pstmt.setString(2, stockNumber);
            pstmt.setString(3, location);
            pstmt.setBigDecimal(4, listedPrice);
            pstmt.setInt(5, mileage);
            pstmt.setString(6, stockStatus);
            pstmt.setDate(7, Date.valueOf(registeredDate));
            return pstmt.executeUpdate();
        }
    }

    public int update(int vehicleId, int importId, String stockNumber, String location, BigDecimal listedPrice,
            int mileage, String stockStatus, LocalDate registeredDate) throws SQLException {
        String sql = ""
                + "UPDATE inventory_vehicles "
                + "SET import_id = ?, stock_number = ?, location = ?, listed_price = ?, mileage = ?, "
                + "    stock_status = ?, registered_date = ? "
                + "WHERE vehicle_id = ?";

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, importId);
            pstmt.setString(2, stockNumber);
            pstmt.setString(3, location);
            pstmt.setBigDecimal(4, listedPrice);
            pstmt.setInt(5, mileage);
            pstmt.setString(6, stockStatus);
            pstmt.setDate(7, Date.valueOf(registeredDate));
            pstmt.setInt(8, vehicleId);
            return pstmt.executeUpdate();
        }
    }
}
