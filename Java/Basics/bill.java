import java.util.*;

public class bill {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter price of pencil\t");
        float pencil = sc.nextFloat();
        System.out.print("enter price of pen\t");
        float pen = sc.nextFloat();
        System.out.print("enter price of eraser\t");
        float eraser = sc.nextFloat();
        float bill = pencil + pen + eraser;
        // calculate total bill with 18% gst

        float total_bill=bill+bill*18/100;
        
        System.out.print("total bill payable =\t");
        System.out.print(total_bill);


    }

}
