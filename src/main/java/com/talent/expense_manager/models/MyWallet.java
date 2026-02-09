package main.java.com.talent.expense_manager.models;

public class MyWallet extends BaseEntity {
    private String accountId;
    private Double balance;

    public MyWallet(String accountId, Double balance) {
        this.accountId = accountId;
        this.balance = balance;
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String acccountId) {
        this.accountId = acccountId;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public void addBalance(int amount){
        balance +=amount;
    }
}
