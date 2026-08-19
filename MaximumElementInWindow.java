import java.util.*;

public class MaximumElementInWindow {
     public static void ElementInWindow(int arr[], int k) {
          Deque<Integer> dq = new ArrayDeque<>();
          for (int i = 0; i < k; i++) {
               // arr[]={6,1,5,1,3,2}
               while (!dq.isEmpty() && arr[i] > dq.getLast()) {
                    System.out.println("arr[i] is " + arr[i]);
                    dq.removeLast();

               }

               dq.addLast(arr[i]);

               System.out.println("dq is " + dq);
          }
          System.out.println("max element in window 1 is " + dq.getFirst());

          System.out.println("dq is " + dq);

          int j = k;
          int window = 2;

          for (int i = k; i < arr.length; i++) {
               if (!dq.isEmpty() && arr[j - k] == dq.getFirst()) {
                    dq.removeFirst();
               }
               j++;
               // arr[]={6,1,5,1,3,2}
               while (!dq.isEmpty() && arr[i] > dq.getLast()) {
                    System.out.println("arr[i] is " + arr[i]);
                    dq.removeLast();
               }

               // arr[]={6,1,5,1,3,2}
               System.out.println("arr[i] is " + arr[i]);
               dq.addLast(arr[i]);

               System.out.println("dq is " + dq);
               System.out.println("max element in " + window + " is " + dq.getFirst());
               window++;
          }

     }

     public static void main(String[] args) {
          // int arr[]={6,1,5,1,3,2};
          // int arr[] = {9, 1, 8, 2, 7};
          int arr[] = { 5, 6, 7, 5 };

          int k = 2;
          ElementInWindow(arr, k);
     }
}
