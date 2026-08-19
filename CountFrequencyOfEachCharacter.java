import java.util.*;
public class CountFrequencyOfEachCharacter {
     public static void  EachCharacter(String str)
     {
          HashMap<Character,Integer>map=new HashMap<>();
          char arr[]=str.toCharArray();
          for(int i=0;i<arr.length;i++)
          {
               char ch=arr[i];
               map.put(ch,map.getOrDefault(ch,0)+1);
          }
          for(Map.Entry<Character,Integer>entry:map.entrySet())
          {
               System.out.println(entry.getKey()+"--->"+entry.getValue());
          }
     }
     public static void main(String[] args) {
          String str="aaabbbacdeea";
          EachCharacter(str);
     }
}
