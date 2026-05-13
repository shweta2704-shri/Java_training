package HW;
import java.util.*;

public class SquareCube {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to find its Square and Cube:");
        int num=sc.nextInt();
        int square=num*num;
        int cube=num*num*num;
        System.out.println("Square of "+num+" is: "+square);
        System.out.println("Cube of "+num+" is: "+cube);
    }
    
}
