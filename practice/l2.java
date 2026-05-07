import java.util.Scanner;

public class l2{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int evenCount=0;
        int oddCount=0;
        int evenSum=0;
        int oddSum=0;
        System.out.print("Enter number of elements:");
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            System.out.print("Enter a number:");
            int k=sc.nextInt();
            if(k%2==0){
                evenCount++;
                evenSum+=k;
            }
            else{
                oddCount++;
                oddSum+=k;
            }
        }
        System.out.print("Count of even number:"+evenCount);
        System.out.print("Count of odd number:"+oddCount);
        System.out.print("Sum of even numbers:"+evenSum);
        System.out.print("Sum of odd number:"+oddSum);
        sc.close();
    }
}