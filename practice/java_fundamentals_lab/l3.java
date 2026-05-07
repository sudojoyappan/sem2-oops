import java.util.Scanner;
// package class.java_fundamentals_lab;

public class l3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int sum=0;
        System.out.print("Enter number of terms of natural numbers:");
        int n=sc.nextInt();
        for(int i =1;i<n;i++){
            sum+=i;
            System.out.println(i);
        }
        
        System.out.println("Sum of the first 10 natural number="+sum);
        sc.close();
    }
}
