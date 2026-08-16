import java.lang.reflect.Array;
import java.util.Arrays;

public class FirstOccurrence {
     public static int   occurrence(int arr[],int target,int arr1[])
     {
          int start=0;
          int end=arr.length-1;
          int ans=-1;
          // Arrays.sort(arr);
          while(start<=end)
          {
               int mid=start+(end-start)/2;
               // 1,2,2,3,4,3,2,2
               // 0 1 2 3 4 5 6 7 
               System.out.println(Arrays.toString(arr));
               System.out.println(Arrays.toString(arr1));
               System.out.println("start :"+start);
               System.out.println("end :"+end);
               System.out.println("mid :"+mid);
               if(arr[mid]==target)
               {
               ans=mid;
                 end=mid-1;   
               }
               else if(target>arr[mid])
               {
                    start=mid+1;
               }
               else
               {
                    end=mid-1;
               }
          }
          System.out.println("--------------------------------------------------------");
          
             return ans;     

     }
     public static void main(String[] args) {
          // int arr[]={1,2,2,3,4,3,2,2};
          int arr[]={1, 2, 2, 2, 2, 3, 3, 4};
         int arr1[]={0,1,2,3,4,5,6,7};
          FirstOccurrence o=new FirstOccurrence();
          int k=2;
          System.out.println("ans is "+o.occurrence(arr,k,arr1));

          

     }
     
}
