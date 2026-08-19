import java.util.HashMap;

public class FruitsIntoBaskets {
     
     public static void IntoBaskets(int arr[],int k)
     {
          HashMap <Integer,Integer> map=new HashMap<>();
          int left=0;
          int length=0;
          int maxlength=0;
      for(int right=0;right<arr.length;right++)
      {
          // int arr[]={1,2,1,1,1,1,1,1,1,3,2,2,3,4,5,2,3,3,4,5,5};
          map.put(arr[right],map.getOrDefault(arr[right],0)+1);
          System.out.println("map.size "+ map.size());
          while(!map.isEmpty() && map.size()>k )
          {
               System.out.println("map size is "+ map.size());
               map.put(arr[left],map.get(arr[left])-1);
               if (map.get(arr[left]) == 0) {
                    map.remove(arr[left]);
                }
               left++;
               System.out.println("left is "+ left );
          }

          length=right-left+1;
          maxlength=Math.max(maxlength, length);
          System.out.println("max length is "+maxlength);

      }
      System.out.println("max length is "+maxlength);
     }
     public static void main(String[] args) {
          int arr[]={1,2,1,1,1,1,1,1,1,3,2,2,3,4,5,2,3,3,4,5,5};
          int k=2;
          IntoBaskets(arr,k);

     }
}
