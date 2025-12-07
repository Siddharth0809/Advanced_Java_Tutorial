package example.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JdbcUtils {

    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        String connectionUrl =
            "jdbc:mysql://localhost:3307/Cdac?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
        
        String userId = "root";
        String password = "root123";

        return DriverManager.getConnection(connectionUrl, userId, password);
    }
}
