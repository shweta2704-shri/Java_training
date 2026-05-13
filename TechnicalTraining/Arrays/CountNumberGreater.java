import java.util.Scanner;
public class CountNumberGreater {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nums[] = { 2, 5, 7, 9, 4 };
        int count = 0;
        System.out.println("Enter the number:");
        int target = sc.nextInt();
        for (int i = 0; i < nums.length; i++) {
            if (target < nums[i]) {
                count = count + 1;
            }
        }
        System.out.println(count);
    }
}
