import java.util.Arrays;

public class solution {
     public int[] runningSum(int[] nums) {
          int prefix=0;
         for(int i=0;i<nums.length;i++)
         {
               // System.out.println("i is "+i);
          //    System.out.println("nums[i]= "+nums[i]);
          //    System.out.println("prefix is "+ prefix);
          //    System.out.println("prefix+num[i]="+(prefix+nums[i]));
             prefix=prefix+nums[i];
             nums[i]=prefix;
         }
         return nums;
 
     }
 public static void main(String[] args) {
     solution sol=new solution();
     int nums[]={1,2,3,4};
     // sol.runningSum(nums);
     System.out.println( Arrays.toString(sol.runningSum(nums)));
     
 }
 public void findMaxLength(int[] nums) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'findMaxLength'");
 }
     
}
