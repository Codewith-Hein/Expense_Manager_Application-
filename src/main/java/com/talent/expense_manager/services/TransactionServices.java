package main.java.com.talent.expense_manager.services;

import main.java.com.talent.expense_manager.models.Transcations;
import main.java.com.talent.expense_manager.models.enum_type.TransactionType;
import main.java.com.talent.expense_manager.repository.AccountRepository;
import main.java.com.talent.expense_manager.repository.TransactionRepository;

import java.time.LocalDate;

public class TransactionServices {



        private final TransactionRepository transactionRepository = new TransactionRepository();
        private final AccountRepository accountRepository = new AccountRepository();
        public void addIncome(int accountId, double amount,String category) {

            Transcations transaction = new Transcations(
                    accountId,
                    amount,
                    TransactionType.INCOME,
                    LocalDate.now()
            );

            transactionRepository.save(transaction);
            accountRepository.updateBalance(accountId, amount);
        }



        public void addExpense(int accountId, double amount, String category) {

            Transcations transaction = new Transcations(
                    accountId,
                    amount,
                    TransactionType.EXPENSE,
                    LocalDate.now()
            );

            transactionRepository.save(transaction);
            accountRepository.updateBalance(accountId, -amount);
        }



    }

