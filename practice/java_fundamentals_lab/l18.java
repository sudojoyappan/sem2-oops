// package class.java_fundamentals_lab;

public class l18 {
    public static void main(String[] args){
        
        int num=10;
        int space=num;
        int c=1;
        for(int i =1;i<num;i++){
            System.out.println();
            for(int k = 0;k<space;k++){
                System.out.print(" ");
            }
            space-=1;
            for(int j=1;j<i;j++){
                System.out.print("* ");
            }
        }
        System.out.print("  ");
        space=num;
        for(int a =num;a>0;a--){
            System.out.println();
            for(int b = num;b>space;b--){
                System.out.print(" ");
            }
            space-=1;
            for(int d=1;d<a;d++){
                System.out.print("* ");
            }
        }
    }
}
