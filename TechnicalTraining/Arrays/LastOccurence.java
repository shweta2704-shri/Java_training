import java.util.*;
public class LastOccurence {
    public static void main(String[] args){
        int nums[]={3,6,8,9,3,45,22,21,45};
        Scanner sc =new Scanner(System.in);
        int lastIndex=-1;
        System.out.println("Enter the target");
        int target=sc.nextInt();
        for(int i=0;i<nums.length;i++){
            if(target==nums[i]){
                lastIndex=i;
            }
        }
System.out.println("Last Occurrence: " + lastIndex);
    }
    
}
