package function;
import java.util.*;
public class secondmin {
    public static void main(String[] args) {
        int a[]={1,5,9,3,6,0};
        Arrays.sort(a);
        int first =a[0];
        int secvar=-1;
        for(int i=1;i<a.length;i++)
        {
            if(a[i]!=first){
                secvar=a[i];
                break;
            }
        }
        System.out.println(secvar);
    }
    
}

