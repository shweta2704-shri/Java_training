package function;
import java.util.*;
interface secondsmallest{
    int findsmlst(int[] a);
}
class test{
    public static void main (String[] args){
        secondsmallest s1=(array)->{
            Arrays.stream(array).sorted().distinct().skip(1).findFirst().orElse(-1);
        };
        int a[]={1,3,5,7,9};
    }
}