package HW;

public class ReverseStringBuilder {
    public static void main(String[] args) {
        String s="Hello Everyone ";
        StringBuilder s1=new StringBuilder(s);
        s1.reverse();
        System.out.println(s1.toString());
    }
    
}
