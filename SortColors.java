import java.util.Arrays;

public class SortColors {
     public static void Colors(int arr[])
     {
          // for(int i=0;i<arr.length;i++)
          // {

          // }
          int left=0;
          int right=arr.length-1;
          int mid=0;
          while(mid<right)
          {
               if(arr[mid]==0)
               {
               // int arr[]={2, 0, 2, 1, 1, 0};
               int temp=arr[left];
               arr[left]=arr[mid];
               arr[mid]=temp;
                    left++;
                    mid++;
               }
               else if(arr[mid]==2)
               {
                    int temp=arr[right];
                    arr[right]=arr[mid];
                    arr[mid]=temp;
                    right--;
               }
               else
               {
                    mid++;
               }
               
          }
          System.out.println("array is "+Arrays.toString(arr));
          
          
     }
     public static void main(String[] args) {
          int arr[]={2, 0, 2, 1,1, 0};
          // int k=2;
          Colors(arr);

     }
}
