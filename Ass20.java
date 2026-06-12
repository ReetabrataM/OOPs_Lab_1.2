import java.util.*;

class Account {
    
    private String accountNumber;
    private String holderName;
    private double balance;

    
    public Account(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    
    public String getHolderName() { return holderName; }
    public void setHolderName(String holderName) { this.holderName = holderName; }
    
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    public void printDetails() {
        System.out.println("Account: " + accountNumber + " | Holder: " + holderName + " | Balance: $" + balance);
    }
}

// subclass: SavingsAccount
class SavingsAccount extends Account {
    private double interestRate; 

    public SavingsAccount(String accountNumber, String holderName, double balance, double interestRate) {
        super(accountNumber, holderName, balance);
        this.interestRate = interestRate;
    }

    public double getInterestRate() { return interestRate; }
    public void setInterestRate(double interestRate) { this.interestRate = interestRate; }

    
    public double calculateYearlyInterest() {
        return getBalance() * (interestRate / 100.0);
    }

    public void printDetails() {
        super.printDetails();
        System.out.println("Type: Savings Account | Interest Rate: " + interestRate + "%");
    }
}

// subclass: CurrentAccount
class CurrentAccount extends Account {
    
    public CurrentAccount(String accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    public void printDetails() {
        super.printDetails();
        System.out.println("Type: Current Account");
    }
}

// Manager Class containing a list of Accounts
class Manager {
    
    private List<Account> accountList;

    public Manager() {
        accountList = new ArrayList<>();
    }

    public void addAccount(Account account) {
        accountList.add(account);
    }

    public List<Account> getAccountList() {
         return accountList;
    }
}


public class Ass20{
    public static void main(String[] args) {
        Manager manager = new Manager();

        
        SavingsAccount sa1 = new SavingsAccount("SA-001", "Alice", 5000.0, 4.5);
        SavingsAccount sa2 = new SavingsAccount("SA-002", "Bob", 12000.0, 5.0);
        
        manager.addAccount(sa1);
        manager.addAccount(sa2);

        
        CurrentAccount ca1 = new CurrentAccount("CA-001", "Charlie", 1500.0);
        CurrentAccount ca2 = new CurrentAccount("CA-002", "Diana", 8000.0);
        CurrentAccount ca3 = new CurrentAccount("CA-003", "Eve", 250.0);
        
        manager.addAccount(ca1);
        manager.addAccount(ca2);
        manager.addAccount(ca3);

        System.out.println("--- Bank Account Details ---\n");

        // 3. Print details of all accounts and calculate interest for SavingsAccounts
        for (Account acc : manager.getAccountList()) {
            acc.printDetails();
            
            // 4. Use 'instanceof' to check if the current account in the loop is a SavingsAccount
            if (acc instanceof SavingsAccount) {
                // Cast the Account to a SavingsAccount to access its specific methods
                SavingsAccount sa = (SavingsAccount) acc;
                System.out.println("Yearly Interest Earned: $" + sa.calculateYearlyInterest());
            }
            System.out.println("----------------------------");
        }
    }
}