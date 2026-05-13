public class ReverseArray {
    public static void main(String[] args){
int nums[]={2,8,9,4,5,3};
System.out.println("Original Array:");
for(int i=0;i<nums.length;i++){
    System.out.print(nums[i] +" ");
}
System.out.println();
System.out.println("Reversed Array:");
for(int i=nums.length-1;i>=0;i--){
    System.out.print(nums[i] +" ");
}
    }
    
}
