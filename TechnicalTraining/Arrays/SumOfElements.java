public class SumOfElements {
    public static void main(String[] args){
        int nums[]={2 , 8,0,9,7,1};
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum=sum+nums[i];
        }
        System.out.println("Sum of elements:=" +sum);
    }
}
