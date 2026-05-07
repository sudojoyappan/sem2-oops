// package class.java_fundamentals_lab;

public class l17 {
    public static void main(String[] args){
        
        int num=10;
        int space=num/2;
        for(int i =1;i<num;i++){
            System.out.println();
            for(int k = 0;k<space;k++){
                System.out.print("");
            }
            space-=1;
            for(int j=1;j<i;j++){
                System.out.print((i+j)%2);
            }
        }
    }
}
