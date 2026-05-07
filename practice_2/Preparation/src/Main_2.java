import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
abstract class Account{
    String accountHolderName;
    String accountNumber;
    double balance;

    Account(String accountHolderName , String accountNumber , double balance){
        this.accountHolderName =accountHolderName;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void displayAccountDetails(){
        System.out.println("Holder name: " + accountHolderName + "\n" + 
                            "Account Number: " + accountNumber + "\n" +
                            "Balance: " + balance );    
    }

    abstract void calculateInterest();

    public final void generateStatement(){
        System.out.println("----------Bank Statement------------" + "\n" +
                            "Holder name: " + accountHolderName + "\n" + 
                            "Account Number: " + accountNumber + "\n" +
                            "Balance: " + balance + "\n" +
                            "------------------------------------");
    }
}
interface TransactionService{
    void deposit(double amount);
    void withdraw(double amount);
}

class PremiumAccount extends Account implements TransactionService{
    double withdrawlLimit;
    final double minBalance = 1000;

    PremiumAccount(String accountHolderName , String accountNumber , double balance , double withdrawlLimit){
        super(accountHolderName , accountNumber , balance);
        this.withdrawlLimit = withdrawlLimit;
    }
    public void displayAccountDetails(){
        System.out.println("Holder name: " + accountHolderName + "\n" + 
                            " Premium Account Number: " + accountNumber + "\n" +
                            "Balance: " + balance + "\n" +
                            "Withdrawl Limit: " + withdrawlLimit );
    }
    public void calculateInterest(){
        System.out.println("interest calculated");
    }

    public void deposit(double amount){
        try{
            if(amount<0){
                throw new Exception("Amount less than 0 cannot be deposited");
            }
            balance = balance + amount;
            System.out.println("Deposited Sucessfully");
        }
        catch(Exception e){
            System.out.println("Error " + e.getMessage());
        }
    }
    public void withdraw(double amount){
        try{
            if((balance-amount)<minBalance){
                throw new Exception("Cannot withdraw below minimum balance");
            }
            balance = balance - amount;
            System.out.println("Withdrawed Succesfully");
        }
        catch(Exception e){
                System.out.println("Error: " + e.getMessage());
        }
        
    }

    public void writeFile(){
        try{
            FileWriter writefile = new FileWriter("accounts.txt" , true);
            writefile.write(accountHolderName + "\n" + accountNumber + "\n" + balance);
            writefile.close();
            
        }
        catch(IOException e){
            System.out.println("Error coudl not write in file");
        }
    }
    public void readFile(){
        try(Scanner readfile = new Scanner(new File("accounts.txt"))){
            while(readfile.hasNextLine()){
                System.out.println(readfile.nextLine());
                
            }
            readfile.close();
        }
        catch(IOException e){
            System.out.println("Error couldnt read file");
        }
        
    }

}
public class Main_2 {
    public static void main(String[] args){
        PremiumAccount acc = new PremiumAccount("Denny" , "1002" , 40000 , 20000);
        acc.displayAccountDetails();
        acc.deposit(100000);
        acc.withdraw(1000);
        acc.calculateInterest();
        acc.generateStatement();
        acc.writeFile();
        acc.readFile();
    }
}
