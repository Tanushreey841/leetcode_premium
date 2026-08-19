// import java.util.Arrays;
import java.util.HashMap;
// import java.util.Map;

public class RemoveDuplicates {
     public static void duplicates(int arr[]) {
          HashMap<Integer, Integer> map = new HashMap<>();
          int index = 0;
          for (int i = 0; i < arr.length; i++) {
               if(!map.containsKey(arr[i]))
               {
                    map.put(arr[i],1);
                    arr[index++] = arr[i];
               }
               
          }

          for (int i = 0; i <index; i++) {
               System.out.print(arr[i] + " ");
          }
          
     }

     public static void main(String[] args) {
          int arr[] = { 1, 2, 2, 3, 4 };
          duplicates(arr);
     }
}
