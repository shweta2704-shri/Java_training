package HW;
import java.util.*;
public class Stackex {
    static int maxsize=10;
    static int[] stack=new int[maxsize];
    static int index1=-1;
    public static void pushOperation(){
        Scanner s1 =new Scanner(System.in);
        if(index1==maxsize-1){
            System.out.println("Stack Overflow");
        }
        else{
            System.out.println("Enter the element to be pushed");
            int element=s1.nextInt();
            index1++;
            stack[index1]=element;
            System.out.println("Element pushed successfully");
        }
    }
    public static void popOperation(){
        if(index1==-1){
            System.out.println("Stack is Empty");
        }else{
            int n=stack[index1];
            index1--;
            System.out.println("Element is Deleted:"+n);
        }
    }
    public static void printOperation(){
        if(index1==-1){
            System.out.println("Stack is empty");
    }
      else {
        System.out.println("Elemeent of stack");
        for(int i=index1;i>=0;i--){
        System.out.println(stack[i]);
        }
    }
}
    public static void main(String[] args) {
       Scanner s1= new Scanner(System.in);
       int choice;
       do{
             System.out.println("1.ADD Element\n2.POP\n3.Print data\n4.Exit");
             System.out.println("Enter your choice");
             choice =s1.nextInt();
             switch(choice){
                case 1:pushOperation();
                break;
                case 2:popOperation();
                break;
                case 3:printOperation();
                break;
                case 4:System.out.println("Exiting Programm...");
                break;
                default:System.out.println("Invalid choice");

             }
       }while(choice!=4);

    }
    
}
