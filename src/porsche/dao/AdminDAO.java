package porsche.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import porsche.db.DBConnection;

public class AdminDAO {

    private static final List<String> TABLE_NAMES = Collections.unmodifiableList(Arrays.asList(
            "users",
            "car_categories",
            "car_models",
            "vehicle_imports",
            "inventory_vehicles",
            "customers",
            "sales"));

    public List<String> getTableNames() {
        return TABLE_NAMES;
    }

    public QueryResult findTableRowCounts() throws SQLException {
        StringBuilder sql = new StringBuilder();

        for (int i = 0; i < TABLE_NAMES.size(); i++) {
            if (i > 0) {
                sql.append(" UNION ALL ");
            }
            sql.append("SELECT '").append(TABLE_NAMES.get(i)).append("' AS table_name, COUNT(*) AS row_count FROM ")
                    .append(TABLE_NAMES.get(i));
        }

        return select(sql.toString());
    }

    public QueryResult findAllFromTable(String tableName) throws SQLException {
        if (!TABLE_NAMES.contains(tableName)) {
            throw new IllegalArgumentException("허용되지 않은 테이블입니다: " + tableName);
        }

        return select("SELECT * FROM " + tableName);
    }

    public QueryResult findAllInventory() throws SQLException {
        return select("SELECT * FROM v_all_inventory ORDER BY vehicle_id");
    }

    public QueryResult findAvailableVehicles() throws SQLException {
        return select("SELECT * FROM v_available_vehicles ORDER BY listed_price, vehicle_id");
    }

    public QueryResult findAllImports() throws SQLException {
        return select("SELECT * FROM v_all_imports ORDER BY import_date, import_id");
    }

    public QueryResult findCategoryStatistics() throws SQLException {
        return select("SELECT * FROM v_category_statistics ORDER BY category_id");
    }

    public QueryResult findSalesmanPerformance() throws SQLException {
        return select("SELECT * FROM v_salesman_performance ORDER BY total_sale_amount DESC, salesman_id");
    }

    public QueryResult findUnsoldInventory() throws SQLException {
        return select("SELECT * FROM v_unsold_inventory ORDER BY registered_date, vehicle_id");
    }

    public QueryResult findUnsoldInventoryCountByStatus() throws SQLException {
        return select(""
                + "SELECT stock_status, COUNT(*) AS vehicle_count "
                + "FROM v_unsold_inventory "
                + "GROUP BY stock_status "
                + "ORDER BY stock_status");
    }

    public QueryResult findVehicleImportManageData() throws SQLException {
        return select(""
                + "SELECT import_id, model_id, vin, exterior_color, interior_color, import_date, import_price, "
                + "       import_country, importer_name, import_status, note "
                + "FROM vehicle_imports "
                + "ORDER BY import_id");
    }

    public QueryResult findInventoryVehicleManageData() throws SQLException {
        return select(""
                + "SELECT vehicle_id, import_id, stock_number, location, listed_price, mileage, stock_status, "
                + "       registered_date "
                + "FROM inventory_vehicles "
                + "ORDER BY vehicle_id");
    }

    public QueryResult findCustomerManageData() throws SQLException {
        return select(""
                + "SELECT customer_id, salesman_id, customer_name, phone, email, address, birth_date, gender, memo "
                + "FROM customers "
                + "ORDER BY customer_id");
    }

    private QueryResult select(String sql) throws SQLException {
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql);
                ResultSet rs = pstmt.executeQuery()) {
            return toQueryResult(rs);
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

    public static class QueryResult {

        private final List<String> columnNames;
        private final List<Object[]> rows;

        public QueryResult(List<String> columnNames, List<Object[]> rows) {
            this.columnNames = columnNames;
            this.rows = rows;
        }

        public List<String> getColumnNames() {
            return columnNames;
        }

        public List<Object[]> getRows() {
            return rows;
        }

        public int getRowCount() {
            return rows.size();
        }
    }
}
