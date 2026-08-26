import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicateWords {
     public static void DuplicateWords(String str) {
          Set<String> set = new HashSet<>();
          StringBuilder s = new StringBuilder();
          String arr[] = str.split(" ");

          for (int right = 0; right < arr.length; right++) {
               if (set.add(arr[right])) {
                    s.append(arr[right]).append(" ");
               }
          }
          System.out.println(s);
     }

     public static void main(String[] args) {
          String str = "Java is easy and Java is powerful";
          DuplicateWords(str);
     }
}
