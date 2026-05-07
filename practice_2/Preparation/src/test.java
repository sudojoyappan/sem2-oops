abstract class Account {
    abstract void calculateInterest();
}

interface Transaction {
    void deposit(double amount);
}

class BankAccount extends Account {
    public String accountHolder;
    private double balance; // Private: Only accessible within BankAccount
    protected String bankName;

    BankAccount(String accountHolder, double balance, String bankName) {
        this.accountHolder = accountHolder;
        this.balance = balance;
        this.bankName = bankName;
    }

    // Standard Getters and Setters
    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void showBalance() {
        System.out.println("Balance : " + balance);
    }

    @Override
    public void calculateInterest() {
        System.out.println("Interest Calculated for generic Bank Account");
    }
}

// Fixed SavingsAccount
class SavingsAccount extends BankAccount implements Transaction {

    // 1. Constructor calling the super class
    SavingsAccount(String accountHolder, double balance, String bankName) {
        super(accountHolder, balance, bankName);
    }

    // 2. Implementing the interface method
    @Override
    public void deposit(double amount) {
        double newBalance = getBalance() + amount;
        setBalance(newBalance);
        System.out.println(amount + " deposited. New balance: " + getBalance());
    }
    
    // 3. Overriding abstract method from Account
    @Override
    public void calculateInterest() {
        System.out.println("Savings Interest Calculated at 4%.");
    }
}
public class test {
    public static void main(String[] args){
        SavingsAccount sacc = new SavingsAccount("Benny" , 1000 , "HDFC");
        sacc.calculateInterest();;
        sacc.deposit(1000);
    }
}
