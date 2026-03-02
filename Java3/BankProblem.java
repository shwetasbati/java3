class BankAccount {
    private String accountNumber;
    private double balance;

    // Constructor 1 (only account number)
    BankAccount(String accountNumber) {
       this.accountNumber = accountNumber;
       this.balance = 0;
    }

    // Constructor 2 (account number + balance)
    BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
     public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        }
    }
    

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }
}

// Savings Account
class SavingAccount extends BankAccount {

    SavingAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (getBalance() - amount >= 1000) {
            super.withdraw(amount);
        } else {
            System.out.println("Minimum balance of 1000 required!");
        }
    }
}

// Current Account
class CurrentAccount extends BankAccount {

    CurrentAccount(String accNo, double balance) {
        super(accNo, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (getBalance() - amount >= -500) {
            super.withdraw(amount);
        } else {
            System.out.println("Overdraft limit exceeded!");
        }
    }
}

// Main class
public class BankProblem {
    public static void main(String[] args) {

        BankAccount s = new SavingAccount("S123", 50000);
        BankAccount c = new CurrentAccount("C456", 2000);

        s.withdraw(3500);
        System.out.println("Savings Balance: " + s.getBalance());

        c.withdraw(2300);
        System.out.println("Current Balance: " + c.getBalance());
    }
}