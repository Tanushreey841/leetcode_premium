import java.util.Arrays;

public class LargestNumberFormed 
{
//   ba > ab
//      ↓
//   b comes first

//   ba < ab
//      ↓
//   a comes first
     public static void NumberFormed(int arr[]) 
     {
          String[] nums = new String[arr.length];

          for(int i=0;i<arr.length;i++)
          {
               nums[i]=String.valueOf(arr[i]);
          }

          Arrays.sort(nums,(a,b)->
          {
               String ab=a+b;
               String ba=b+a;
                return ba.compareTo(ab); 
     }
     );

     for(String s:nums)
     {
          System.out.print(s);
     }
     }
          
     
     public static void main(String[] args) {
          int arr[] = { 3, 30, 34, 5, 9 };
          NumberFormed(arr);
     }
}

