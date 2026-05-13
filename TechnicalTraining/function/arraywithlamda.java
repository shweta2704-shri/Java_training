package function;
import java.util.*;
public class arraywithlamda {
    public static void main(String[] args) {
        int a[]={1,2,3,4,5};
        Arrays.stream(a).forEach(n->System.out.println(n));

        
    }
}
