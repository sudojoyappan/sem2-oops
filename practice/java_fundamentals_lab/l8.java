// package class.java_fundamentals_lab;
import java.util.Scanner;
public class l8 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int num=1;
        int sum=0;
        System.out.println("The odd numbers are:");
        for(int i=1;i<n;i++){
            num+=2;
            sum+=num;
            System.out.println(num);
        }
        sc.close();
        System.out.println("Sum of the above odd numbers is:"+sum);
    }
}
