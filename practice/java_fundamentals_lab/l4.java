// package class.java_fundamentals_lab;
import java.util.Scanner;

public class l4 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        double sum=0;
        double avg=0;
        for(int i =1;i<11;i++){
            System.out.println("Enter a number:");
            double num=sc.nextDouble();
            sum+=num;
        }
        avg=sum/10;
        System.out.println("Sum:"+sum);
        System.out.println("Avg:"+avg);
    }
}
