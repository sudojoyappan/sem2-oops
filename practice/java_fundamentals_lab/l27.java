import java.util.Scanner;

public class l27{
    public static long fact(int n){
        long res=1;
        for(int i=2;i<=n;i++){
            res*=i;
        }
        return res;
    }
    public static void main(String[] args) {
        int n=0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        n=sc.nextInt();
        System.out.println("Enter a number:");
        int x=sc.nextInt();

    }
}