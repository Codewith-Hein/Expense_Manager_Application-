package main.java.com.talent.expense_manager.models;

public class Account extends BaseEntity {

    private int accountId;
    private String accountName;
    private String dateOfBirth;
    private int balance;


    public String getBalance() {
        return String.valueOf(balance);
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public Account(String accountName, String dateOfBirth, int balance) {
        super();
        this.accountName = accountName;
        this.dateOfBirth = dateOfBirth;
        this.balance=balance;


    }
    public int getId() {
        return accountId;
    }

    public Account(int id, String accountName, double balance) {
    }

    public int getAccountId() {
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }



    @Override
    public String toString() {
        return "Account{" +
                "accountId='" + accountId + '\'' +
                ", accountName='" + accountName + '\'' +
                ", dateOfBirth='" + dateOfBirth + '\'' +

                '}';
    }


}