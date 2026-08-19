import java.util.HashMap;
import java.util.Map;

public class FindTheMostFrequentCharacter {
     public static void MostFrequentCharacter(String str)
     {
          HashMap<Character,Integer>map=new HashMap<>();
          char arr[]=str.toCharArray();
          for(int i=0;i<arr.length;i++)
          {
               char ch=arr[i];
               map.put(ch,map.getOrDefault(ch,0)+1);
          }
          int maxval=0;
          char maxkey=' ';

           for(Map.Entry<Character,Integer>entry:map.entrySet())
          {
               System.out.println(entry.getKey()+"--->"+entry.getValue());
               if(entry.getValue()>maxval)
               {
                    maxval=entry.getValue();
                    maxkey=entry.getKey();
               }


          }
          System.out.println("most friquent char is "+maxkey+" is "+maxval);
     }
     public static void main(String[] args) {
          String str="aaabbbacdeea";
          MostFrequentCharacter(str);
     }
}
