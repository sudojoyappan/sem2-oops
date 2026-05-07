class BankAccount{
    public String accountHolder;
    private double balance;
    protected String bankName;

    BankAccount(String accountHolder, double balance , String bankName){
        this.accountHolder = accountHolder;
        this.balance = balance;
        this.bankName = bankName;
    }

    public void set_balance(double balance){
        this.balance = balance;
    }
    public void set_bankName(String bankName){
        this.bankName = bankName;
    }
    public double get_balance(){
        return balance;
    }
    

    public void showBalance(){
        System.out.print("Balance : " + balance);
    }
}
class SavingsAccount extends BankAccount{

    SavingsAccount(String accountHolder , double balance , String bankName){
        super(accountHolder , balance , bankName);
    }

    public void displayinfo(){
        System.out.print("Bank Account Holder: " + accountHolder + " \n" + "Bank Name : " + bankName + "\n");
    }


} 

public class Main_1 {
    public static void main(String[] args){
        BankAccount acc = new BankAccount("Benny" , 1000 , "HDFC");
        SavingsAccount sacc = new SavingsAccount("Benny" , 1000 , "HDFC");

        acc.showBalance();
        sacc.displayinfo();
        sacc.showBalance();
    }
}
