package main.java.com.talent.expense_manager.services;


import main.java.com.talent.expense_manager.services.SqlConnector;
import java.sql.Connection;

public class TestDB {
    public static void main(String[] args) {
        try (Connection con = SqlConnector.getConnection()) {
            System.out.println("✅ Database Connected Successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}