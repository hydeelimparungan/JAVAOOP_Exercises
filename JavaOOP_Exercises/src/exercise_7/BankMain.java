package exercise_7;

import java.util.ArrayList;

class Account {
    String accountNumber;
    String accountHolder;
    double balance;
    
    public Account(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }
}

class Bank {
    ArrayList<Account> accounts = new ArrayList<>();
    
    public void addAccount(Account account) {
        accounts.add(account);
    }
    
    public void removeAccount(String accountNumber) {
        accounts.removeIf(account -> account.accountNumber.equals(accountNumber));
    }
    
    public boolean deposit(String accountNumber, double amount) {
        for (Account account : accounts) {
            if (account.accountNumber.equals(accountNumber)) {
                account.balance += amount;
                return true; // Success
            }
        }
        return false; // Account not found
    }
    
    public boolean withdraw(String accountNumber, double amount) {
        for (Account account : accounts) {
            if (account.accountNumber.equals(accountNumber)) {
                if (account.balance >= amount) {
                    account.balance -= amount;
                    return true; // Success
                }
                return false; // Insufficient funds
            }
        }
        return false; // Account not found
    }
}

public class BankMain {
    public static void main(String[] args) {
        Bank bank = new Bank();
        Account acc1 = new Account("001", "John", 1000);
        Account acc2 = new Account("002", "Mary", 2000);
        
        bank.addAccount(acc1);
        bank.addAccount(acc2);
        
        boolean depositSuccess = bank.deposit("001", 500);
        boolean withdrawSuccess = bank.withdraw("002", 300);
        
        System.out.println("John's balance: " + acc1.balance); // Should be 1500
        System.out.println("Mary's balance: " + acc2.balance); // Should be 1700
        System.out.println("Deposit successful: " + depositSuccess);
        System.out.println("Withdrawal successful: " + withdrawSuccess);
    }
}