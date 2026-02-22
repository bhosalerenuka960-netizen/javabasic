import java.util.*;
public class Total_Cost {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        float pencil = sc.nextFloat();
        float pen = sc.nextFloat();
        float eraser = sc.nextFloat();
        float total = pencil+pen+eraser;

        System.out.println("total cost is"+total);
        float newTotal = total +(0.18f*total);
        System.out.println("total cost with gst is"+newTotal);
        sc.close();
    }

}
   