import java.util.Scanner;

class Student{
    
    int[] mark = new int[5];
    Scanner inp = new Scanner(System.in);

    public void calculate(){

        for(int i = 0 ; i < 5 ; i++){
        System.out.print("Enter mark: ");
        int m = inp.nextInt();
        mark[i] = m;
        }

        try{
            System.out.print(mark[11]);
            
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.print("Array index out of bounds " + "\n");
        }
        finally{
            System.out.print("done with exception 1");
        }
        try{
            int div = mark[2]/0;
        }
        catch(ArithmeticException e){
            System.out.print("Division by 0 not possible");
        }

        inp.close();
    }
    
}
public class Main {
    public static void main(String[] args){
        Student s = new Student();
        s.calculate();
    }
}
