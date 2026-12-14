package com.mycompany.studentcrud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DBConnection {

    private static volatile boolean schemaInitialized = false;

    private static String envOrDefault(String key, String fallback) {
        String value = System.getenv(key);
        return (value != null && !value.trim().isEmpty()) ? value.trim() : fallback;
    }

    public static Connection getConnection() {
        Connection con = null;

        String host = envOrDefault("MYSQLHOST", envOrDefault("DB_HOST", "localhost"));
        String port = envOrDefault("MYSQLPORT", envOrDefault("DB_PORT", "3306"));
        String database = envOrDefault("MYSQLDATABASE", envOrDefault("DB_NAME", "studentdb"));
        String user = envOrDefault("MYSQLUSER", envOrDefault("DB_USER", "root"));
        String password = envOrDefault("MYSQLPASSWORD", envOrDefault("DB_PASSWORD", "root"));

        String url = "jdbc:mysql://" + host + ":" + port + "/" + database
                + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, password);
            ensureSchema(con);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }

    private static void ensureSchema(Connection con) {
        if (schemaInitialized || con == null) {
            return;
        }
        synchronized (DBConnection.class) {
            if (schemaInitialized) {
                return;
            }
            try (Statement st = con.createStatement()) {
                st.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS users ("
                    + "id INT AUTO_INCREMENT PRIMARY KEY, "
                    + "username VARCHAR(50) NOT NULL UNIQUE, "
                    + "password VARCHAR(50) NOT NULL)"
                );
                st.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS student ("
                    + "id INT PRIMARY KEY, "
                    + "name VARCHAR(100) NOT NULL, "
                    + "age INT NOT NULL, "
                    + "marks INT NOT NULL)"
                );

                boolean hasUsers = false;
                try (ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM users")) {
                    if (rs.next()) {
                        hasUsers = rs.getInt(1) > 0;
                    }
                }

                if (!hasUsers) {
                    st.executeUpdate(
                        "INSERT INTO users (username, password) VALUES ('admin', 'admin123')"
                    );
                    try (ResultSet srs = st.executeQuery("SELECT COUNT(*) FROM student")) {
                        if (srs.next() && srs.getInt(1) == 0) {
                            st.executeUpdate(
                                "INSERT INTO student (id, name, age, marks) VALUES "
                                + "(101, 'John Doe', 20, 85), "
                                + "(102, 'Priya Sharma', 21, 92)"
                            );
                        }
                    }
                }

                schemaInitialized = true;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
