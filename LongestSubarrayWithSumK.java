public class LongestSubarrayWithSumK {
     public static void SubarrayWithSumK(int arr[],int k)
     {
          //u need to find the lognest length with sum as k which  is 5 
          // int arr[]={1, 2, 1, 1, 1, 3, 2};
          //            0  1  2  3  4  5  6
          // int j=0;
          // int i=0;
         
        int left = 0;
        int sum = 0;
        int maxLength = 0;
        int length=0;

        
         
        for (int right = 0; right < arr.length; right++) 
          {
          sum=sum+arr[right];
          while(sum>k)
          {
               sum=sum-arr[left];
               left++;
          }
          if (sum==k)
          {
              length=right-left;
              maxLength=Math.max(maxLength, length);
          }
     }
     System.out.println("Longest Length = " + maxLength);

     }
     public static void main(String[] args) {
          int arr[]={1, 2, 6, 1, 5, 2,1, 1,1,1,1};
          int k=7;
          SubarrayWithSumK(arr,k);
     }
}
