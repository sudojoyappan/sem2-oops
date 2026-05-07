import java.util.Scanner;

public class p1{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter width:");
        double a = scanner.nextDouble();
        System.out.print("Enter height:");
        double b = scanner.nextDouble();
        double area = a*b;
        System.out.println("Area of rectangle is "+area);
        scanner.close();
    }
}