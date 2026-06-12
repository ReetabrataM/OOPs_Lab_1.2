class BankAccount {
    private final int accountNumber;
    private double balance;
    private String ownerName;
    private static int accountCounter = 100; // Static counter for unique account numbers

    // constructor
    public BankAccount(String ownerName, double initialBalance) {
        this.accountNumber = ++accountCounter; // Auto-increment account number
        this.ownerName = ownerName;
        this.balance = initialBalance;
    }

    // check balance
    public double getBalance() {
        return balance;
    }

    // deposit
    public void add(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    // withdraw
    public void substract(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient funds or invalid amount");
        }
    }

    // getter for display details
    public int getAccountNumber() {
        return accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    @Override
    public String toString() {
        return String.format("Acc No: %d | Owner: %-10s | Balance: $%.2f", accountNumber, ownerName, balance);
    }
}

class AccountManager {
    private BankAccount[] accounts;
    private int accountCount; // Tracks the actual number of accounts stored
    private static final int MAX_ACCOUNTS = 1000; // Fixed capacity for the array

    public AccountManager() {
        this.accounts = new BankAccount[MAX_ACCOUNTS];
        this.accountCount = 0;
    }

    // Create Account
    public void createAccount(String name, double initialDeposit) {
        if (accountCount < MAX_ACCOUNTS) {
            accounts[accountCount] = new BankAccount(name, initialDeposit);
            accountCount++;
        } else {
            System.out.println("Cannot create account. Bank is at full capacity.");
        }
    }

    // Delete Account
    public void deleteAccount(int number) {
        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].getAccountNumber() == number) {
                // Shift all subsequent elements one position to the left to close the gap
                for (int j = i; j < accountCount - 1; j++) {
                    accounts[j] = accounts[j + 1];
                }
                // Nullify the last element to clean up and decrement the count
                accounts[accountCount - 1] = null;
                accountCount--;
                return;
            }
        }
        System.out.println("Account not found for deletion.");
    }

    // Credit (Deposit)
    public void credit(int number, double amount) {
        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].getAccountNumber() == number) {
                accounts[i].add(amount);
                return;
            }
        }
        System.out.println("Account not found.");
    }

    // Debit (Withdraw)
    public void debit(int number, double amount) {
        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].getAccountNumber() == number) {
                accounts[i].substract(amount);
                return;
            }
        }
        System.out.println("Account not found.");
    }

    // Print all details
    public void printAllAccounts() {
        if (accountCount == 0) {
            System.out.println("No accounts to display.");
            return;
        }
        for (int i = 0; i < accountCount; i++) {
            System.out.println(accounts[i]);
        }
    }
}

public class prog13 {
    public static void main(String[] args) {
        AccountManager manager = new AccountManager();

        manager.createAccount("Alice", 1000.0);
        manager.createAccount("Bob", 1500.0);
        manager.createAccount("Charlie", 2000.0);
        manager.createAccount("Diana", 2500.0);
        manager.createAccount("Ethan", 3000.0);

        // Credit/Debit
        manager.credit(101, 500);  
        manager.debit(103, 200);   
        
        // Deleting an account to test the array shift
        manager.deleteAccount(102);
        
        // Printing details
        System.out.println("--- Current Bank Accounts ---");
        manager.printAllAccounts();
    }
}