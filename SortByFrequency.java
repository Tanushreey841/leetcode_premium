import java.util.*;

public class SortByFrequency {
     public static void  ByFrequency(int arr[])
     {
          HashMap<Integer,Integer> map=new HashMap<>();
          for(int i=0;i<arr.length;i++)
          {
               map.put(arr[i], map.getOrDefault(arr[i],0)+1);
          }
          int j=0;
          System.out.println(map);
          ArrayList<Integer> list = new ArrayList<>(map.keySet());
          Collections.sort(list,(a,b)->map.get(a)-map.get(b)); //sort map key  by its value 
          System.out.println(list);
          for(int key:list)
          {
               while(map.get(key)>0)
               {
                    arr[j]=key;
                    j++;
                    map.put(key, map.get(key)-1);
               }
          }
          System.out.println(Arrays.toString(arr));


     }
     public static void main(String[] args) {
          int arr[]={1,1,1,1,1,1, 2, 2,2,2, 3,3,3};
          ByFrequency(arr);
     }
}
