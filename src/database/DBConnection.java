package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        try {

            Class.forName(
            "com.microsoft.sqlserver.jdbc.SQLServerDriver");

            Connection con =
            DriverManager.getConnection(

            "jdbc:sqlserver://localhost:1433;"
            + "databaseName=ShopEasyDB;"
            + "encrypt=true;"
            + "trustServerCertificate=true",

            "sa",
            "123456");

            return con;

        } catch(Exception e){

            e.printStackTrace();
        }

        return null;
    }
}