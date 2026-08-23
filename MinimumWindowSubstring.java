import java.util.*;
public class MinimumWindowSubstring {

     public static void  Substring(String s,String t)
     {   
          // Queue<Character> q=new ArrayDeque();
          // HashSet <Character>set=new HashSet<>();
          HashMap<Character,Integer>map=new HashMap<>();
          char arr1[]=s.toCharArray();
          char arr2[]=t.toCharArray();

          int j=0;
          for(int i=0;i<arr2.length;i++)
          {
               map.put(arr2[i],map.getOrDefault(arr2,0)+1);
          }
          for(int i=0;i<arr2.length;i++)
               {
                  if(!map.containsKey(arr2[i])) 
                  {
                    // A D O B E C O D E B A N C
                    j++;
                    
                   }
                   
               }
     }
    public static void main(String[] args) {
     String s = "ADOBECODEBANC";
     String t = "ABC";
     Substring(s,t);
    } 
}
