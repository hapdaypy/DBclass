package porsche.dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;

import porsche.db.DBConnection;

public class VehicleImportDAO {

    public int insert(int modelId, String vin, String exteriorColor, String interiorColor, LocalDate importDate,
            BigDecimal importPrice, String importCountry, String importerName, String importStatus, String note)
            throws SQLException {
        String sql = ""
                + "INSERT INTO vehicle_imports "
                + "(model_id, vin, exterior_color, interior_color, import_date, import_price, import_country, "
                + " importer_name, import_status, note) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, modelId);
            pstmt.setString(2, vin);
            pstmt.setString(3, exteriorColor);
            pstmt.setString(4, interiorColor);
            pstmt.setDate(5, Date.valueOf(importDate));
            pstmt.setBigDecimal(6, importPrice);
            pstmt.setString(7, importCountry);
            pstmt.setString(8, importerName);
            pstmt.setString(9, importStatus);
            pstmt.setString(10, note);
            return pstmt.executeUpdate();
        }
    }

    public int update(int importId, int modelId, String vin, String exteriorColor, String interiorColor,
            LocalDate importDate, BigDecimal importPrice, String importCountry, String importerName,
            String importStatus, String note) throws SQLException {
        String sql = ""
                + "UPDATE vehicle_imports "
                + "SET model_id = ?, vin = ?, exterior_color = ?, interior_color = ?, import_date = ?, "
                + "    import_price = ?, import_country = ?, importer_name = ?, import_status = ?, note = ? "
                + "WHERE import_id = ?";

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, modelId);
            pstmt.setString(2, vin);
            pstmt.setString(3, exteriorColor);
            pstmt.setString(4, interiorColor);
            pstmt.setDate(5, Date.valueOf(importDate));
            pstmt.setBigDecimal(6, importPrice);
            pstmt.setString(7, importCountry);
            pstmt.setString(8, importerName);
            pstmt.setString(9, importStatus);
            pstmt.setString(10, note);
            pstmt.setInt(11, importId);
            return pstmt.executeUpdate();
        }
    }
}
