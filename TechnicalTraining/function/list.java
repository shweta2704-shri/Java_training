package function;
import java.util.*;
public class list {
    public static void main(String[] args){
        List<Integer> list =Arrays.asList(2,4,6,8,10);
        List<Integer> data =list.stream().distinct().sorted((a,b)->(b-a)).toList();
        System.out.println(data);
        //

    }
    
}
