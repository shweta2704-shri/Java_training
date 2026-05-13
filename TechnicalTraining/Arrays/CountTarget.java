import java.util.*;

public class CountTarget {
    public static void main(String[] args) {
        int nums[] = { 6, 4, 2, 2, 23, 7, 8, 5, 0, 5, 98, 12 };
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the target");
        int target = sc.nextInt();
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            if (target == nums[i]) {
                count = count + 1;
            }
        }
        System.out.println("The target occurs "+count +" times in the arrayS");
    }

}
