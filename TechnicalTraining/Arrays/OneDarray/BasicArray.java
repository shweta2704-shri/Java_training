package OneDarray;

public class BasicArray {
    public static void main(String[] args) {

        int a[] = {1, 2, 3, 45, 5};

        int sum = 0;
        int max = a[0];   // initialize with first element
        int min = a[0];

        for (int i = 0; i < a.length; i++) {   // ✅ FIXED LOOP
            sum = sum + a[i];
            System.out.println(" Sum:" + sum);

            if (a[i] > max) {
                max = a[i];
            }

            if (a[i] < min) {
                min = a[i];
            }
        }

        System.out.println("Final Sum:" + sum);
        System.out.println("Max:" + max);
        System.out.println("Min:" + min);
    }
}
