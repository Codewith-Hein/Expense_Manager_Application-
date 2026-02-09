package main.java.com.talent.expense_manager.repository;

import main.java.com.talent.expense_manager.models.Transcations;
import main.java.com.talent.expense_manager.services.SqlConnector;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class TransactionRepository {

    public void save(Transcations transaction) {

        String sql = """
            INSERT INTO transactions
            (account_id, amount, transaction_type, transaction_date)
            VALUES (?, ?, ?, ?)
        """;

        try (Connection con = SqlConnector.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, transaction.getAccountId());
            ps.setDouble(2, transaction.getAmount());
            ps.setString(3, transaction.getTransactionType().name());
            ps.setDate(4, java.sql.Date.valueOf(transaction.getDate()));

            ps.executeUpdate();
            System.out.println("✅ Transaction saved");

        } catch (Exception e) {
            System.out.println("❌ Failed to save transaction");
            e.printStackTrace();
        }
    }
}
