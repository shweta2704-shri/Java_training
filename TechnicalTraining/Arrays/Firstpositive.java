public class Firstpositive {
    public static void main(String[] args){
        int nums[]={-6,0,-1,0,2,4,9,-1,};
        int pos=-1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>0){
                pos=nums[i];
                break;
            }
        }
        System.out.println(pos);
    }
}
