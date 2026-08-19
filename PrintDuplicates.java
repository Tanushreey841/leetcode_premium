import java.util.*;
public class PrintDuplicates {
     public static void Duplicates(int arr[] ) 
     {
          HashMap <Integer,Integer> map=new HashMap<>();
          for(int i=0;i<arr.length;i++)
          {
               map.put(arr[i],map.getOrDefault(arr[i],0)+1);
          }
          for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
               System.out.println(entry.getKey() + " -> " + entry.getValue());
           }
           System.out.print("Duplicates are " );
          for(Map.Entry<Integer,Integer> entry:map.entrySet())
          {
               if(entry.getValue()>1)
                         {
                              System.out.print(entry.getKey()+ " ");
                         }


          }
     }

     public static void main(String[]args)
     {
          int arr[]={1,2,2,3,3,4,4,5};
          Duplicates(arr);
     }
}
