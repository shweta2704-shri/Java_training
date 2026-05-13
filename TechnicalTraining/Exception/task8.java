package Exception;
import java.util.*;
class NegativeAgeException extends Exception{
    public NegativeAgeException(String str){
        super(str);
    }
    }
//Negative age
public class task8 {
    public static void main(String[] args) throws Exception {
        try{
        int age=-3;
        if(age<0){
            throw new NegativeAgeException("Age cannot be negative");
        }System.out.println(age);
    }catch(NegativeAgeException e){
        System.out.println();
    }
    }
}
