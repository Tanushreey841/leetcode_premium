import java.util.*;
public class FirstNonRepeatingElement {
     public static void NonRepeatingElement(int arr[])
     {
          HashMap<Integer,Integer>map=new HashMap<>();
          for(int i=0;i<arr.length;i++)
          {
               map.put(arr[i],map.getOrDefault(arr[i],0)+1);
          }

          for(Map.Entry<Integer,Integer> entry:map.entrySet())
          {
               System.out.println(entry.getKey()+"-->"+entry.getValue());
          }
          for(int i=0;i<arr.length;i++)
          {
               if(map.get(arr[i])==1)
               {
                    System.out.println("First non repeating element is "+arr[i]);
                    return;
               }
          }
     }
     public static void main(String[]args)
     {
          int arr[] = { 2, 2, 3, 3, 4,5,6};
          NonRepeatingElement(arr);
     }

     
}
