package porsche.dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import porsche.dao.AdminDAO.QueryResult;
import porsche.db.DBConnection;

public class SalesmanDAO {

    public QueryResult findAvailableVehicles() throws SQLException {
        return select("SELECT * FROM v_available_vehicles ORDER BY listed_price, vehicle_id");
    }

    public QueryResult findAvailableVehiclesByPriceRange(BigDecimal minPrice, BigDecimal maxPrice)
            throws SQLException {
        String sql = ""
                + "SELECT * "
                + "FROM v_available_vehicles "
                + "WHERE listed_price BETWEEN ? AND ? "
                + "ORDER BY listed_price, vehicle_id";

        return select(sql, minPrice, maxPrice);
    }

    public QueryResult findMyCustomers(int salesmanId) throws SQLException {
        String sql = ""
                + "SELECT customer_id, salesman_id, customer_name, phone, email, address, birth_date, gender, "
                + "       registered_at, memo "
                + "FROM customers "
                + "WHERE salesman_id = ? "
                + "ORDER BY customer_id";

        return select(sql, salesmanId);
    }

    public QueryResult findMySales(int salesmanId) throws SQLException {
        String sql = ""
                + "SELECT * "
                + "FROM v_all_sales "
                + "WHERE salesman_id = ? "
                + "ORDER BY sale_date, sale_id";

        return select(sql, salesmanId);
    }

    private QueryResult select(String sql, Object... params) throws SQLException {
        try (Connection conn = DBConnection.getSalesmanConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                pstmt.setObject(i + 1, params[i]);
            }

            try (ResultSet rs = pstmt.executeQuery()) {
                return toQueryResult(rs);
            }
        }
    }

    private QueryResult toQueryResult(ResultSet rs) throws SQLException {
        ResultSetMetaData metaData = rs.getMetaData();
        int columnCount = metaData.getColumnCount();

        List<String> columnNames = new ArrayList<String>();
        for (int i = 1; i <= columnCount; i++) {
            columnNames.add(metaData.getColumnLabel(i));
        }

        List<Object[]> rows = new ArrayList<Object[]>();
        while (rs.next()) {
            Object[] row = new Object[columnCount];
            for (int i = 1; i <= columnCount; i++) {
                row[i - 1] = rs.getObject(i);
            }
            rows.add(row);
        }

        return new QueryResult(columnNames, rows);
    }
}
