import java.util.Scanner;


public class App {
    public static void main(String[] args) throws Exception {
        float[] hourlyTemperatures = new float[24];
        for(int i = 0;i<hourlyTemperatures.length;i++){
            hourlyTemperatures[i]=(20+i)/2;
        }
        float sum = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("1.Find Average");
        System.out.println("2.Identify Extremes");
        System.out.println("3.Alert triggers");
        System.out.println("Enter which option u wanna choose:");
        int ch = sc.nextInt();
        if(ch==1){
            for(float j:hourlyTemperatures){
                sum+=j;
            }
            System.out.println("The Average is"+sum/24);
        }
        else if(ch==2){
            float min = 40;
            float max = 10;
            for (float j:hourlyTemperatures){
                if(j<min){
                    min=j;
                }
                if(j>max){
                    max=j;
                }
            }
            System.out.println("Max:"+max);
            System.out.println("Min:"+min);
        }
        else if(ch==3){
            for(float j:hourlyTemperatures){
                if(j>35){
                    System.out.println("ALERT!");
                }
            }
        }






        
    }
}
