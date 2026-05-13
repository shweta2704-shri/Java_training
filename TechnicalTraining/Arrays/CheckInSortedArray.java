import java.util.Scanner;
public class CheckInSortedArray {
public static void main(String[] args){

Scanner sc=new Scanner(System.in);

System.out.println("Enter the size of array");
int size=sc.nextInt();
int a[]=new int[size];
System.out.println("Enter the element");
for(int i=0;i<size;i++){
a[i]=sc.nextInt();
}
//check whether it is decreasing  or not
boolean isDecreasing = true;

        for (int i = 0; i < size - 1; i++) {
            if (a[i] < a[i + 1]) {   // decreasing nahi hai
                isDecreasing = false;
                break;
            }
        }

        if (isDecreasing) {
            System.out.println("Array is in decreasing order");
        } else {
            System.out.println("Array is NOT in decreasing order");
        }
    }
}