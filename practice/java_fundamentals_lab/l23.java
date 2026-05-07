import java.util.Scanner;

public class l23 {
    public static void main(String[] args){
        int sum=0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n=sc.nextInt();
        for(int i=0;i<=n;i++){
            sum+=(i*2);
        }
        System.out.println("The sum of "+n+" natural numbers is "+sum);
        sc.close();
    }
}