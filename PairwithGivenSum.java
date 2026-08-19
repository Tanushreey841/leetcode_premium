// import java.util.*;
// Pattern 3: Two Pointer Pattern
//Find two elements in the array whose sum is equal to a given target value.
//here elemnet is sorted so use to pointer .If element was unsorted then u sholud use hashmap
public class PairwithGivenSum {
     public static void  pair(int arr[],int k)
     {
          int i=0;
          int j=arr.length-1;
          while(i<j)
          {
               
               if(arr[i]+arr[j]==k)
               {
                    System.out.println("pair found  "+arr[i]+" , "+arr[j]);
                    i++;
                    j--;
               }
               else if(arr[i]+arr[j]>k)
               {
                    j--;
               }
               else
               {
                    i++;
               }
          }
     }

     public static void main(String[]args)
     {

          int arr[]={1, 2,3,3, 4, 7, 9};
          int k=6;
          pair(arr,k);
     }
     
}
