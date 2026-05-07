import java.util.ArrayList;
import java.util.Arrays;

package class.java_fundamentals_lab;
public class l20 {
    public static void main(String[] args){
        ArrayList l=["A","B","C","D","E","F","G"];
        int num=10;
        for(int i =1;i<num;i++){
            System.out.println();
            for(int j=1;j<i;j++){
                System.out.print(l[j]);
            }
            for(int k=i;k>0;k--){
                System.out.print(l[k]);
            }
        }
    }
}
