package porsche.db;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DBInitializer {

    private static final String[] RESET_SCRIPT_FILES = {
            "01_schema.sql",
            "02_sample_data.sql",
            "03_views_and_statistics.sql"
    };

    private final SqlScriptRunner scriptRunner;

    public DBInitializer() {
        this.scriptRunner = new SqlScriptRunner();
    }

    public int resetDatabase() throws Exception {
        int totalExecutedCount = 0;

        prepareDatabase();

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            try {
                dropExistingObjects(conn);

                for (String scriptFile : RESET_SCRIPT_FILES) {
                    Path scriptPath = findSqlFile(scriptFile);
                    totalExecutedCount += scriptRunner.run(conn, scriptPath);
                }

                conn.commit();
            } catch (Exception e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }

        return totalExecutedCount;
    }

    private void prepareDatabase() throws Exception {
        try (Connection conn = DBConnection.getServerConnection();
                Statement stmt = conn.createStatement()) {
            stmt.execute("CREATE DATABASE IF NOT EXISTS DBTEST DEFAULT CHARACTER SET utf8mb4 DEFAULT COLLATE utf8mb4_0900_ai_ci");
            stmt.execute("CREATE USER IF NOT EXISTS 'user1'@'localhost' IDENTIFIED BY '1234'");
            stmt.execute("ALTER USER 'user1'@'localhost' IDENTIFIED BY '1234'");
            stmt.execute("GRANT ALL PRIVILEGES ON DBTEST.* TO 'root'@'localhost'");
            stmt.execute("REVOKE ALL PRIVILEGES, GRANT OPTION FROM 'user1'@'localhost'");
            stmt.execute("GRANT SELECT, INSERT, UPDATE ON DBTEST.* TO 'user1'@'localhost'");
            stmt.execute("FLUSH PRIVILEGES");
        }
    }

    private void dropExistingObjects(Connection conn) throws Exception {
        List<String> views = new ArrayList<String>();
        List<String> tables = new ArrayList<String>();

        String sql = "SELECT TABLE_NAME, TABLE_TYPE "
                + "FROM information_schema.TABLES "
                + "WHERE TABLE_SCHEMA = DATABASE()";

        try (Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                String tableName = rs.getString("TABLE_NAME");
                String tableType = rs.getString("TABLE_TYPE");

                if ("VIEW".equalsIgnoreCase(tableType)) {
                    views.add(tableName);
                } else {
                    tables.add(tableName);
                }
            }
        }

        try (Statement stmt = conn.createStatement()) {
            stmt.execute("SET FOREIGN_KEY_CHECKS = 0");

            for (String view : views) {
                stmt.execute("DROP VIEW IF EXISTS " + quoteIdentifier(view));
            }

            for (String table : tables) {
                stmt.execute("DROP TABLE IF EXISTS " + quoteIdentifier(table));
            }

            stmt.execute("SET FOREIGN_KEY_CHECKS = 1");
        }
    }

    private String quoteIdentifier(String name) {
        return "`" + name.replace("`", "``") + "`";
    }

    private Path findSqlFile(String fileName) {
        Path[] candidates = {
                Paths.get("my_sql", fileName),
                Paths.get("sql", "22011694-22011653", "my_sql", fileName),
                Paths.get("..", "my_sql", fileName)
        };

        for (Path candidate : candidates) {
            if (Files.exists(candidate)) {
                return candidate;
            }
        }

        throw new IllegalStateException("SQL file not found: " + fileName);
    }

    public static void main(String[] args) {
        DBInitializer initializer = new DBInitializer();

        try {
            int executedCount = initializer.resetDatabase();
            System.out.println("Database reset completed.");
            System.out.println("Total executed statements: " + executedCount);
        } catch (Exception e) {
            System.out.println("Database reset failed.");
            e.printStackTrace();
        }
    }
}
