// package class.java_fundamentals_lab;
import java.util.Scanner;
public class l6 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        for(int i=1;i<11;i++){
            System.out.println(num+"x"+i+"="+num*i);
        }
        sc.close();
    }
}
