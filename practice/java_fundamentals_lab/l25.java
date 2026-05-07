import java.util.Scanner;

public class l25 {
    public static void main(String[] args){
        double sum=0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n=sc.nextInt();
        for(double i=1;i<=n;i++){
            sum+=(1/i);
        }
        System.out.print(sum);
        sc.close();
    }
}