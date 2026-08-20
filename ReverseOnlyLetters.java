public class ReverseOnlyLetters {
     public  String ReverseOnlyLetters(String str)
     {
          char arr[]=str.toCharArray();
          int start = 0;
          int end = arr.length - 1;
          while (start < end) {
               if(!Character.isLetter(arr[start]))
               {
                    start++;
               }

               if (!Character.isLetter(arr[end])) 
               {
                    end--;
               }
               // System.out.println();

               char temp = arr[start];
               arr[start] = arr[end];
               arr[end] = temp;
               start++;
               end--;

          }
          String ans = new String(arr);
          return ans;
     }
     public static void main(String[] args) {
          ReverseOnlyLetters l=new ReverseOnlyLetters();
          String str = "-a---b-";
          String Final=l.ReverseOnlyLetters(str);
          System.out.println("Answer is "+ Final);
     }
}
