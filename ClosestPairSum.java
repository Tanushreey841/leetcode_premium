public class ClosestPairSum {
     public static void pair(int arr[], int k) {
          int diff;
          int left = 0;
          int right = arr.length - 1;
          int mindiff = Integer.MAX_VALUE;
          while (left < right) {
               int sum = arr[left] + arr[right];
               if (sum > k) {
                    // arr[]= {1,3,6,8}
                    diff = Math.abs(k - sum);
                    System.out.println("left is "+arr[left]+" "+"right is "+arr[right]);
                    System.out.println("sum is "+sum);
                    System.out.println("diff is "+diff);
                    System.out.println("----------------------------------------------");
                         mindiff = Math.min(mindiff, diff);
                         System.out.println("min diff is " + mindiff);
                    right--;
               } 
               else if(sum<k) {
                    diff = Math.abs(k - sum);
                    
                              
                              mindiff = Math.min(mindiff, diff);
                              System.out.println("left is "+arr[left]+" "+"right is "+arr[right]);
                              System.out.println("sum is "+sum);
                              System.out.println("diff is "+diff);
                              System.out.println("----------------------------------------------");
                    left++;       

               }
                else{
                    mindiff = 0;
                    System.out.println("min diff is 0");
                    return;
                }

          }
          System.out.println("min diff is " + mindiff);
     }

     public static void main(String[] args) {
          int arr[] = { 1, 4,6, 18, 12 };
          int k = 10;
          pair(arr, k);
     }
}
