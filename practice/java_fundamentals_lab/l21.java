package class.java_fundamentals_lab;

public class l21 {
    public static void main(String[] args){
        int num=10;
        for(int i =1;i<num;i++){
            System.out.println();
            for(int j=1;j<i;j++){
                System.out.print(j);
            }
            for(int k=i;k>0;k--){
                System.out.print(k);
            }
        }
    }
}
