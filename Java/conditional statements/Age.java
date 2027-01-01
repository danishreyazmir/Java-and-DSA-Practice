import java.util.*;

public class Age {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter age of a person :");
        int age = scn.nextInt();

        if (age > 19) {
            System.out.print("Adult");
        }
        else if(age >=13 && age <=19 ){
            System.out.println("Teenager");
        }
        else {
            System.out.println("Child");
        }

    }

}
