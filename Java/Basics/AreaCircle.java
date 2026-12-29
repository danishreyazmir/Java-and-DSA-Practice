import java.util.Scanner;

public class AreaCircle {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter radius of a circle \t");
        float radius = sc.nextFloat();
        float area = 3.14f * radius * radius;
        System.out.print("Area of a circle \t");
        System.out.print(area);

    }

}
