import java.util.*;
public class CountDistinctElements {
     public static void DistinctElements(int arr[])
     {
      
          
          int count=0;
          HashMap <Integer,Integer> map=new HashMap<>();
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
               count++;    
          }
          System.out.println("total unique element is "+count);
     }
 
     public static  void main(String[]args)
     {
          int arr[]={2,2,3,3,4,5,5,6,7,8};
          DistinctElements(arr);
     }
}
