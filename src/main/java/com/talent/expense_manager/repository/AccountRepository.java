package main.java.com.talent.expense_manager.repository;

import main.java.com.talent.expense_manager.models.Account;
import main.java.com.talent.expense_manager.services.SqlConnector;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class AccountRepository {

    public Account save(Account account) {
        String sql = """
                    INSERT INTO `accounts` (account_name, date_of_birth,balance)
                        VALUES ( ?, ?, ?)
                """;

        try (
                Connection con = SqlConnector.getConnection();
                PreparedStatement ps = con.prepareStatement(
                        sql,
                        Statement.RETURN_GENERATED_KEYS
                );
        ) {

            ps.setString(1, account.getAccountName());
            ps.setString(2, account.getDateOfBirth());
            ps.setString(3, account.getBalance());


            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                account.setAccountId(rs.getInt(1)); // 🔥 THIS LINE IS KEY
            }


            System.out.println("✅ Account saved to database");

        } catch (Exception e) {
            System.out.println("❌ Failed to save account");
            e.printStackTrace();


        }
        return account;
    }

    public void updateBalance(int accountId, double amount) {

        String sql = "UPDATE accounts SET balance = balance + ? WHERE id = ?";

        try (Connection con = SqlConnector.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, amount);
            ps.setInt(2, accountId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public Account findById(int accountId) {

        String sql = """
            SELECT id, account_name, balance
            FROM accounts
            WHERE id = ?
        """;

        try (Connection con = SqlConnector.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, accountId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Account(
                        rs.getInt("id"),
                        rs.getString("account_name"),
                        rs.getDouble("balance")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public double getBalanceById(int accountId) {

        String sql = "SELECT balance FROM accounts WHERE id = ?";

        try (Connection con = SqlConnector.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, accountId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble("balance");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

}
