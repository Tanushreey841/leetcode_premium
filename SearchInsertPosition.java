import java.util.*;
public class SearchInsertPosition {
     public  int  InsertPosition(int arr[],int k)
     {
          int start=0;
          int end=arr.length-1;
          int first=-1;
          int last=0;
          Arrays.sort(arr);
          System.out.println("array is "+Arrays.toString(arr));
          while(start<=end)
          {
               int mid=start+(end-start)/2;
               if(arr[mid]==k)
               {    
                    end=mid-1;
                    return mid;
               }
               else if(k<arr[mid])
               {
                   end=mid-1;
               }
               else
                    {
                    start=mid+1;
               }
          }
          return start;
     }
     public static void main(String[] args) 
     {
          // int arr[]={1,2,3,2,2,2,2,2,4,2,3};
          int arr[]={1,2,3,5};
          int k=1;
          SearchInsertPosition o=new SearchInsertPosition();
          o.InsertPosition(arr,k);
          System.out.println(o.InsertPosition(arr,k));

     }
}
