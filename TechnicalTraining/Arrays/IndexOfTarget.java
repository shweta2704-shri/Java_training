import java.util.Scanner;
public class IndexOfTarget {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size;
        int target;
        int index = -1;
      
        System.out.println("Enter the size of array");
        size = sc.nextInt();
          int a[] = new int[size];
        System.out.println("Enter the elements of an array");
        for (int i = 0; i < size; i++) {
            a[i] = sc.nextInt();
        }
        System.out.println("Enter the target");
        target = sc.nextInt();
        for (int i = 0; i < size; i++) {
            if (target == a[i]) {
                index = i;
            } 
        }
        if(index==-1){
            System.out.println("Not Found");
        }
        else
        System.out.println("Found at " + index);
    }
}
