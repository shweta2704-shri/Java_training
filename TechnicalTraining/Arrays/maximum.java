import java.util.*;
public class maximum{
public static void main(String[] args){
int nums[] ={3,1,7,9,4};;
int max=nums[0];
for(int i=1;i<nums.length;i++)
{
if(max<nums[i]){
max=nums[i];
}
}
System.out.println("Maximum:=" +max);
}
}