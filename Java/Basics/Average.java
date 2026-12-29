import java.util.*;
public class Average {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("enter 1st Number\t");
        int a= sc.nextInt();
        System.out.println("enter 2nd Number\t");
        int b=sc.nextInt();
        System.out.print("enter 3rd Number\t");
        int c=sc.nextInt();
        int avg=(a+b+c)/3;

        System.out.print("average of two numbers :\t");
        System.out.println(avg);
        
    }
}
