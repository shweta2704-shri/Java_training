package HW;

public class palindromepointer {
    static boolean palindrome(int n){
        String str=Integer.toString(n);
        int leftpointer=0;
        int rightpointer=str.length()-1;
        while(leftpointer<rightpointer){
            if(str.charAt(leftpointer)!=str.charAt(rightpointer)){
                return false;

            }
            leftpointer++;
            rightpointer--;
        }
        return true;
    }
    public static void main(String[] args) {
        int a=12321;
        System.out.println(palindrome(a));
    }
}
