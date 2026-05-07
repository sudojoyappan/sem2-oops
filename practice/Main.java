import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a Number:");
        int a = scanner.nextInt();
        System.out.print("Enter a Mathematical operation(+,-,*,/):");
        String operator = scanner.next();
        System.out.print("Enter a Another Number:");
        int b = scanner.nextInt();
        if (operator.equals("+")){
            System.out.println(a+b);
        }
        else if (operator.equals("-")){
            System.out.println(a-b);
        }
        else if(operator.equals("*")){
            System.out.println(a*b);
        }
        else if (operator.equals("/")){
            System.out.println(a/b);
        }
        else{
            System.out.println("Invalid Mathematical Operator");
        }
        scanner.close();
        
    }
}
