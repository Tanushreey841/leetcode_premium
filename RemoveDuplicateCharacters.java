import java.util.HashMap;
import java.util.Map;

public class RemoveDuplicateCharacters {

     public static void DuplicateCharacters(String str) {
          char arr[] = str.toCharArray();
          HashMap<Character, Integer> map = new HashMap<>();
          for (int i = 0; i < arr.length; i++) {
               char ch = arr[i];
               map.put(ch, map.getOrDefault(ch, 0) + 1);
          }
          int index=0;
          for (Map.Entry<Character, Integer> entry : map.entrySet()) {
               
              if(entry.getValue()==0) 
              {
               map.remove(entry.getKey());
              }
              arr[index]=entry.getKey();
              map.put(entry.getKey(),entry.getValue()-1);
              index++;
          }

          String str1=new String(arr,0,index);
          System.out.println("String is "+str1);

     }

     public static void main(String[] args) {
          String str = "aaabbccdeeefffgg";
          DuplicateCharacters(str);
     }
}
