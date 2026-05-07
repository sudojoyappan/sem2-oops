import java.util.Scanner;

public class l22 {
    public static void main(String[] args){
        int fact = 1;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to calculate factorial:");
        int n=sc.nextInt();
        if(n==0){
            System.out.println("The factorial of the given number is 1");
        }
        else if(n==1){
            System.out.println("The factorial of the given number is 1");
        }
        else{
            for(int i=1;i<=n;i++){
                fact*=i;
                
        }
        System.out.println("The factorial of "+n+" is "+fact);
        }
        sc.close();
    }
}