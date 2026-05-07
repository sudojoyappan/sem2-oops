import java.util.Scanner;
public class l24 {

    public static long calculateFactorial(int n) {
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    public static void main(String[] args){
        double sum=0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n=sc.nextInt();
        System.out.println("Enter number of terms:");
        int terms=sc.nextInt();
        for(int x=0;x<terms;x++){
            if(x%2==0){
                sum-=Math.pow(n,x*2)/calculateFactorial(x*2);
            }
            else{
                sum+=Math.pow(n,x*2)/calculateFactorial(x*2);
            }
        }
        System.out.println(-sum);
        sc.close();
    }
}