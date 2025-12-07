package example.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DataRetrievalMain {

    public static void main(String[] args) {

        String driverClass = "com.mysql.cj.jdbc.Driver";
        try {
            Class.forName(driverClass);
            System.out.println("Driver Loaded");
        } catch (Exception e) {
            e.printStackTrace();
        }

        String connectionUrl = "jdbc:mysql://localhost:3307/Cdac?useSSL=false&allowPublicKeyRetrieval=true";
        String userId = "root";
        String password = "root123";

        try (
            Connection dbConnection = DriverManager.getConnection(connectionUrl, userId, password);
            Statement stmt = dbConnection.createStatement();
        ) {

            String sqlQuery =
            		
                "select student_name , student_city , student_id from students";

            ResultSet rs = stmt.executeQuery(sqlQuery);

            while (rs.next()) {
                String name = rs.getString(1);
                String city = rs.getString(2);
                int id = rs.getInt(3);
                System.out.println(id + " , " + name + " , " + city );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


