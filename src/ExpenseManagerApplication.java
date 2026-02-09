import main.java.com.talent.expense_manager.models.Account;
import main.java.com.talent.expense_manager.services.AccountServies;
import main.java.com.talent.expense_manager.services.TransactionServices;

import java.util.Scanner;

public class ExpenseManagerApplication {

    static Scanner sc = new Scanner(System.in);
    static AccountServies accountServices = new AccountServies();
    static TransactionServices transactionService = new TransactionServices();

    static Account loggedInAccount;


    public static void main(String[] args) {

        System.out.println("=== Welcome to Finance Tracker ===");
        System.out.println("Do you already have an account? (y/n)");

        String choice = sc.nextLine().trim().toLowerCase();
        Account currentAccount = null;

        if (choice.equals("y")) {
            currentAccount = loginAccount();
        } else if (choice.equals("n")) {
            currentAccount = createNewAccount();

        } else {
            System.out.println("❌ Invalid choice. Restart app.");
            return;
        }

        if (currentAccount != null) {
            mainMenu(currentAccount);
        }
    }

    // ================= LOGIN =================
    static Account loginAccount() {
        System.out.print("Enter Account ID: ");
        int accountId = Integer.parseInt(sc.nextLine());

        Account account = AccountServies.getAccountById(accountId);

        if (account == null) {
            System.out.println("❌ Account not found.");
            return null;
        }

        System.out.println("✅ Welcome back, " + account.getAccountName());
        return account;
    }

    // ================= CREATE =================
    static Account createNewAccount() {
        System.out.println("\n=== Create New Account ===");

        System.out.print("Enter Account Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Date of Birth (dd-mm-yyyy): ");
        String dob = sc.nextLine();

        System.out.print("Enter your balance:  ");
        int balance = sc.nextInt();
        sc.nextLine();

        Account account = accountServices.createAccount(name, dob, balance);

        loggedInAccount = account;

        if (account != null) {
            System.out.println("✅ Account created. Your ID is: " + loggedInAccount.getAccountId());
        }

        loggedInAccount = accountServices.createAccount(name, dob, balance);

        if (loggedInAccount == null) {
            System.out.println("❌ Account creation failed.");
            return account;
        }

        System.out.println("✅ Account created. Your ID is: "
                + loggedInAccount.getId());


        return account;
    }

    // ================= MENU =================
    static void mainMenu(Account account) {
        while (true) {
            System.out.println("\n=== Finance Tracker ===");
            System.out.println("Account: " + account.getAccountName());


            System.out.println("1. Expense");
            System.out.println("2. Income");
            System.out.println("3. View Balance");
            System.out.println("4. View All Transactions");
            System.out.println("0. Exit");

            System.out.print("Choose option: ");

            int option;
            try {
                option = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("❌ Invalid input.");
                continue;
            }

            switch (option) {
                case 1 ->expenseMenu(loggedInAccount);
                case 2 ->  incomeMenu(loggedInAccount);
                case 3 -> {
                    double balance = accountServices.getBalance(loggedInAccount.getId());
                    System.out.println("💰 Current Balance: " + balance);
                }

                case 4 -> System.out.println("Transaction list coming next...");
                case 0 -> {
                    System.out.println("👋 Bye!");
                    return;
                }
                default -> System.out.println("❌ Invalid option.");
            }
        }
    }

    static void incomeMenu(Account account) {

        try {
            System.out.print("Enter income amount: ");
            double amount = Double.parseDouble(sc.nextLine());

            System.out.print("Enter income category (Salary / Tip / Freelance): ");
            String category = sc.nextLine().trim();

            if (!category.equalsIgnoreCase("Salary") &&
                    !category.equalsIgnoreCase("Tip") &&
                    !category.equalsIgnoreCase("Freelance")) {
                System.out.println("❌ Invalid income input");
                return;
            }

            TransactionServices transactionService = new TransactionServices();
            transactionService.addIncome(account.getId(), amount, category);

            System.out.println("✅ Income added successfully");

        } catch (Exception e) {
            System.out.println("❌ Invalid income input");
        }
    }

    static void expenseMenu(Account account) {

        try {
            System.out.print("Enter expense amount: ");
            double amount = Double.parseDouble(sc.nextLine());

            System.out.print("Enter expense category (Food / Coffee / Transport): ");
            String category = sc.nextLine();

            TransactionServices transactionService = new TransactionServices();
            transactionService.addExpense(account.getId(), amount, category);

            System.out.println("✅ Expense added successfully");

        } catch (Exception e) {
            System.out.println("❌ Invalid expense input");
        }
    }



    static void showBalance() {
        Account acc = AccountServies.getAccountById(loginAccount().getAccountId());
        System.out.println("💰 Current Balance: $" + acc.getBalance());
    }


}
