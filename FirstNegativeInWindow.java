import java.util.*;

public class FirstNegativeInWindow {

     public static void NegativeInWindow(int arr[], int k) {
          Queue<Integer> q = new ArrayDeque<>();
          for (int i = 0; i < k; i++) 
          {
               // arr[]={12, -1, -7, 8, -15, 30, 16, -28};
               if(arr[i]<0)
               {
                    q.add(arr[i]);
               }
               
          }
          System.out.println("negative no  from window 1  is "+q.peek());
          System.out.println(q);  
          int window=2;       

          for (int i = k; i < arr.length; i++) 
               {
                    // arr[]={12, -1, -7, 8, -15, 30, 16, -28};
                    
                    if(arr[i]<0)
                    {
                         q.add(arr[i]);

                    }
                    if(!q.isEmpty())
                         {
                              System.out.println("negative no  from "+window +" is "+ q.peek());
                              window++;
                            q.poll();  
                         //    System.out.println("after removing element from queue q is "+q);
                         System.out.println(q);    
     

                         }
                   

     
               }
     }

     public static void main(String[] args) {
          int arr[] = { 12, -1, -7, 8, -15, 30, 16, -28 ,-30};
          int k = 3;
          NegativeInWindow(arr, k);
     }
}
