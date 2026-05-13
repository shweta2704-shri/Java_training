import java.util.*;
public class TargetAppearOnce {
    
    public static void main(String[] args){
        int nums[]={3,6,8,9,3,45,22,21,45};
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the target");
        int target=sc.nextInt();
        boolean value = false;
        for(int i=nums.length-1;i>0;i--){
            if(nums[i]==target){
                value=true;
            }
        }
        System.out.println(value);
    }
    
}
