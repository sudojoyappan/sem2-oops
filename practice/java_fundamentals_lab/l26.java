import java.util.Scanner;

public class l26 {
    public static void main(String[] args){
        int sum=0;
        int t=0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            t=(i*10)+9;
            sum+=t;
        }
        System.out.println(sum);
        sc.close();
    }
}