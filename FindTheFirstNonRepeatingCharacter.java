import java.util.HashMap;
import java.util.Map;
public class FindTheFirstNonRepeatingCharacter {
     public static void  NonRepeatingCharacter(String str)
     {
          HashMap<Character,Integer>map=new HashMap<>();
          char arr[]=str.toCharArray();
          for(int i=0;i<arr.length;i++)
          {
               char ch=arr[i];
               map.put(ch,map.getOrDefault(ch,0)+1);
          }
          char value;

          for(int i=0;i<arr.length;i++)
               {
                    char ch=arr[i];
                     if(map.get(arr[i])==1)
                    {
                         System.out.println("first non repeating char is "+ arr[i]);
                         break;
                    }
                    
               }
     }
     public static void main(String[] args) {
          String str="swiss";
          NonRepeatingCharacter(str);
     }
}
