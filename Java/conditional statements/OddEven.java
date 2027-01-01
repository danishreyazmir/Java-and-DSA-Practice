import java.util.*;

public class OddEven {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter a Number:");
        int number= scn.nextInt();


        //if else
            if (number%2==0){
                System.out.println("Number is Even");
            }
            else{
                System.out.println("Number is Odd");


            }
        
    }
    
}
