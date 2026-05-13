import java.util.Scanner;

public class CountEven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array");
        int size = sc.nextInt();
        int count = 0;
        int a[] = new int[size];
        System.out.println("Enter the elements of array");
        for (int i = 0; i < size; i++) {
            a[i] = sc.nextInt();
        }
        for (int i = 0; i < size; i++) {
            System.out.println(a[i]);
            
        }
        //count even
        for(int i=0;i<size;i++){
            if (a[i] % 2 == 0) {
                count = count + 1;
            }
        }
        System.out.println("Even numbers are:"+count);
    }
}
