package HW;
import java.util.ArrayList;
public class task21array {
    public static void main(String[] args) {
        int a[]={4,7,1,8,5};
        ArrayList <Integer> l1=new ArrayList<>();
        for(int n:a){
            if(n%2!=0){
                l1.add(n);
            }
        }
        System.out.println(l1);
    }
}
