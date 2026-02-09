package main.java.com.talent.expense_manager.services;

import main.java.com.talent.expense_manager.models.Account;
import main.java.com.talent.expense_manager.repository.AccountRepository;

public class AccountServies {

    private static final AccountRepository accountRepository = new AccountRepository();


    public Account createAccount(String name, String dateOfBirth,int balance){

        if( name.isEmpty() || dateOfBirth.isEmpty()){
            System.out.println("❌ All fields are required");
            return null;
        }


        Account account=new Account(name,dateOfBirth,balance);


        return accountRepository.save(account);
    }
    public static Account getAccountById(int accountId) {
        return accountRepository.findById(accountId);
    }
    public double getBalance(int accountId) {
        return accountRepository.getBalanceById(accountId);
    }


}
