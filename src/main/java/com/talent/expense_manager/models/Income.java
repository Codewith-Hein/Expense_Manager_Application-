package main.java.com.talent.expense_manager.models;

import main.java.com.talent.expense_manager.models.enum_type.ExpenseType;
import main.java.com.talent.expense_manager.models.enum_type.IncomeType;

class Income extends BaseEntity {

    private Long id;
    private String acccountId;
    private Double balance;
    IncomeType incomeType;

    public Income(Long id, String acccountId, Double balance, IncomeType incomeType) {
        this.id = id;
        this.acccountId = acccountId;
        this.balance = balance;
        this.incomeType = incomeType;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAcccountId() {
        return acccountId;
    }

    public void setAcccountId(String acccountId) {
        this.acccountId = acccountId;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public IncomeType getIncomeType() {
        return incomeType;
    }

    public void setIncomeType(IncomeType incomeType) {
        this.incomeType = incomeType;
    }
}

