package main.java.com.talent.expense_manager.models;

import main.java.com.talent.expense_manager.models.enum_type.TransactionType;
import java.time.LocalDate;

public class Transcations extends BaseEntity {

    private int accountId;
    private double amount;
    private TransactionType transactionType;
    private LocalDate date;

    public Transcations(int accountId,
                        double amount,
                        TransactionType transactionType,
                        LocalDate date) {
        this.accountId = accountId;
        this.amount = amount;
        this.transactionType = transactionType;
        this.date = date;
    }

    public int getAccountId() {
        return accountId;
    }

    public double getAmount() {
        return amount;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public LocalDate getDate() {
        return date;
    }
}
