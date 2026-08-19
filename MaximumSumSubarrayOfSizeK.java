public class MaximumSumSubarrayOfSizeK {

     public static void SubarrayOfSizeK(int arr[], int k) {
          // arr[]={2,1,5,1,3,2}
          int sum = 0;
          int maxSum = 0;
          int j = k;
          for (int i = 0; i < j; i++) {
               sum = sum + arr[i];
               System.out.println("max sum of first window is "+sum);
          }//now k=3
          maxSum = Math.max(maxSum, sum);
          for (int i = j; i < arr.length; i++) {
               System.out.println("j is "+j);
               sum = sum - arr[i-k]+arr[i];
               System.out.println("arr[k-i] "+arr[i-k]);
               System.out.println("sum is "+sum);
               maxSum = Math.max(maxSum, sum);
          }

          System.out.println("Maximum Sum Subarray Of Size 3 is  "+maxSum);

     }

     public static void main(String[] args) {
          int arr[] = { 2, 1, 5, 1, 3, 2 };
          int k = 3;
          SubarrayOfSizeK(arr, k);
     }
}
