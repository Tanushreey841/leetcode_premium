import java.util.*;
///imp concepts
public class SortCharactersAccordingToFrequency {
     public static void AccordingToFrequency(String str) {
          HashMap<Character, Integer> map = new HashMap<>();
          char arr[] = str.toCharArray();
          int max = 0;
          int index = 0;
          for (int i = 0; i < arr.length; i++) {
               map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
          }
               // taaannuusshreee
               char maxKey = ' ';
               int maxValue = 0;
              List<Map.Entry<Character,Integer>>list=new ArrayList<>(map.entrySet());
              list.sort((a,b)->b.getValue()-a.getValue());
              StringBuilder b=new StringBuilder();
              for(Map.Entry<Character,Integer>entry:list)
              {
               char key=entry.getKey();
               int val=entry.getValue();
               for (int i= 0; i <val; i++) {
                    b.append(key);
                }
              }
               System.out.println("ans is " + b);

          

     }

     public static void main(String[] args) {
          String str = "taaannuusshreee";
          AccordingToFrequency(str);
     }
}
