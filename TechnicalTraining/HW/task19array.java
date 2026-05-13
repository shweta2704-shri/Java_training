package HW;
import java.util.HashSet;
public class task19array {
    public static void main(String[] args) {
        int a[]={2,3,4,9,7,4};
        HashSet <Integer> s1=new HashSet<>();
        int data=-1;
        for(int n:a){
            if(s1.contains(n)){
                data=n;
                break;
            }
            s1.add(n);
        }
        System.out.println(data);
    }
    
}
