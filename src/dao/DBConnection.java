package dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    static Connection con;

    public static Connection getConnection() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/ecommerce_db",
                    "root",
                    "@Navii27"
            );

            System.out.println("Database Connected Successfully!");

        } catch(Exception e) {

            System.out.println("Connection Failed!");
            System.out.println(e);
        }

        return con;
    }
}