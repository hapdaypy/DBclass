package porsche.db;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class SqlScriptRunner {

    public int run(Connection conn, Path sqlFilePath) throws IOException, SQLException {
        String sqlScript = Files.readString(sqlFilePath, StandardCharsets.UTF_8);

        sqlScript = sqlScript.replace("\uFEFF", "");
        sqlScript = sqlScript.replaceAll("(?m)^\\s*--.*$", "");
        sqlScript = sqlScript.replaceAll("(?s)/\\*.*?\\*/", "");

        String[] sqlStatements = sqlScript.split(";");
        int executedCount = 0;

        try (Statement stmt = conn.createStatement()) {
            for (String sql : sqlStatements) {
                sql = sql.trim();

                if (sql.isEmpty()) {
                    continue;
                }

                if (sql.toUpperCase().startsWith("SOURCE ")) {
                    continue;
                }

                stmt.execute(sql);
                executedCount++;
            }
        }

        return executedCount;
    }
}
