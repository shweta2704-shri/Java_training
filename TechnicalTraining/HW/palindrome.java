package HW;
import java.util.*;
public class palindrome {
    public static void main(String[] args){
        int n;
        System.out.println("Enter the number");
        Scanner sc=new Scanner(System.in);
        n=sc.nextInt();
        int temp=n;
        int reverse=0;
        //Reverse number
        while(n>0){
            reverse=reverse*10 + n%10;
            n=n/10;
        }
        if(reverse==temp)
        {
            System.out.println("This is a palindrome number");
        }
        else
        {
            System.out.println("This is not a palindrome number");
        }

    }
    
}
