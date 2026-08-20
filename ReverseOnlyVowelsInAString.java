public class ReverseOnlyVowelsInAString {
     public String OnlyVowelsInAString(String str) {
          str.toLowerCase();
          char arr[] = str.toCharArray();
          int start = 0;
          int end = arr.length - 1;
          while (start < end) {
               if ("aeiouAEIOU".indexOf(arr[start]) == -1) 
               {
                    start++;
               }

               if ("aeiouAEIOU".indexOf(arr[end]) == -1)
               {
                    end--;
               }
               char temp = arr[start];
               arr[start] = arr[end];
               arr[end] = temp;
               start++;
               end--;
          }
          // System.out.println(arr);
          String ans = new String(arr);
          return ans;
     }

     public static void main(String[] args) {
          ReverseOnlyVowelsInAString o = new ReverseOnlyVowelsInAString();
          String str = "AgEdgIdOdU";
          String Final = o.OnlyVowelsInAString(str);
          System.out.println("answer is " + Final);

     }
}
