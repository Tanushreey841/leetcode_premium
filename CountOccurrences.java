import java.util.*;
public class CountOccurrences {
     public static void Occurrences(int arr[],int k)
     {
          int start=0;
          int end=arr.length-1;
          int first=0;
          int last=0;
          Arrays.sort(arr);
          System.out.println("array is "+Arrays.toString(arr));
          while(start<=end)
          {
               int mid=start+(end-start)/2;
               if(arr[mid]==k)
               {
                    first=mid;
                    end=mid-1;
               }
               else if(k>arr[mid])
               {
                    start=mid+1;
               }
               else
               {
                    end=mid-1;
               }
          }


               start=0;
               end=arr.length-1;
          while(start<=end)
               {
                    int mid=start+(end-start)/2;
                    if(arr[mid]==k)
                    {
                         last=mid;
                         start=mid+1;
                    }
                    else if(k>arr[mid])
                    {
                         start=mid+1;
                    }
                    else
                    {
                         end=mid-1;
                    }
               }
          System.out.println("count is "+(last-first+1));

     }
     public static void main(String[] args) 
     {
          int arr[]={1,2,3,2,2,2,4,2,3};
          int k=2;
          Occurrences(arr,k);
     }
}
