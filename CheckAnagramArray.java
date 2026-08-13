// import java.util.Arrays;
import java.util.HashMap;
// import java.util.Map;
public class CheckAnagramArray {
     public static void AnagramArray(int arr1[],int arr2[])
     {
          HashMap<Integer, Integer> map = new HashMap<>();
       
          for (int i = 0; i < arr1.length; i++) 
          {
               map.put(arr1[i],map.getOrDefault(arr1[i],0)+1);
          }
          for(int i=0;i<arr2.length;i++)
          {
               map.put(arr2[i],map.get(arr2[i])-1);
               if(map.get(arr2[i])==0)
               {
                    map.remove(arr2[i]);
               }
          }
          System.out.println(map.size());
          if(map.isEmpty())
          {
               System.out.println("arr1 and 2 is anagram");
          }
          else
          {
               System.out.println("arr1 and 2 is not a anagram");
          }

     }
     public static void main(String[] args) {
          int arr1[] = { 1, 2, 2, 3, 4 };
          int arr2[] = { 1, 2, 2, 3, 4 };
          AnagramArray(arr1,arr2);
     }
}
