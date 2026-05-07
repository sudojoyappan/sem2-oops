// package class.java_fundamentals_lab;

public class l13 {
    public static void main(String[] args){
        
        int num=10;
        int space=num/2;
        int c=1;
        for(int i =1;i<num;i++){
            System.out.println();
            for(int k = 0;k<space;k++){
                System.out.print(" ");
            }
            space-=1;
            for(int j=1;j<i;j++){
                if(c>10) {
                	System.out.print(c+" ");
                	c+=1;
                }
                else {
                System.out.print(c+"  ");
                c+=1;
                }
            }
        }
    }
}
