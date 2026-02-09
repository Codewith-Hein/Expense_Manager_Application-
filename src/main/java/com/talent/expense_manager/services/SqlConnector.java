package main.java.com.talent.expense_manager.services;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SqlConnector {

    private static final String URL = "jdbc:mysql://localhost:3306/mywallet_db";
    private static final String USER = "root";
    private static final String PASSWORD = "rootsql111";
    private static final String Driver = "com.mysql.cj.jdbc.Driver";


    static {
        try {
            Class.forName(Driver);

        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Mysql driver not found", e);
        }

    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL,USER,PASSWORD);

    }

}
