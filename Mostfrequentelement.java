import java.util.*;
public class Mostfrequentelement {
     public static void frequentElement(int arr[])
     { int max=0;
     int key=-1;
          HashMap <Integer,Integer>map=new HashMap<>();

          for(int i=0;i<arr.length;i++)
          {
               map.put(arr[i],map.getOrDefault(arr[i], 0)+1);

          }
         
          for(Map.Entry<Integer,Integer> entry:map.entrySet())
          {
               System.out.println(entry.getKey()+"-->"+entry.getValue());
               if(entry.getValue()>max)
               {
                    max=entry.getValue();
                    key=entry.getKey();
               }
          }
          System.out.println("the element with max repitation is "+ key);
     }

     public static void main(String[]args)
     {
          int arr[]={1,2,2,3,3,4,4,4,4,4,5};
          frequentElement(arr);
     }

}
