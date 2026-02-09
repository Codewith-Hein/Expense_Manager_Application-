package main.java.com.talent.expense_manager.models;

import main.java.com.talent.expense_manager.models.enum_type.ExpenseType;

class Expense extends BaseEntity {
    private Long id;
    private String accountId;
    private Double balance;
    ExpenseType expenseType;

    public Expense(Long id, String accountId, Double balance, ExpenseType expenseType) {
        this.id = id;
        this.accountId = accountId;
        this.balance = balance;
        this.expenseType = expenseType;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public ExpenseType getExpenseType() {
        return expenseType;
    }

    public void setExpenseType(ExpenseType expenseType) {
        this.expenseType = expenseType;
    }
}