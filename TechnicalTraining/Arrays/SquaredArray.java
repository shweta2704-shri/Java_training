import java.util.ArrayList;
public class SquaredArray {
    public static void main(String[] args){
        int nums[]={3,6,9,7,2};
        ArrayList <Integer> squaredList = new ArrayList<>();
        System.out.println("Original array:");
        for(int i=0;i<nums.length;i++){
            System.out.print(nums[i] +" ");
        }
        System.out.println();
        for(int num:nums){
            squaredList.add(num*num);
        }
        System.out.println(squaredList);

        


    }
    
}
