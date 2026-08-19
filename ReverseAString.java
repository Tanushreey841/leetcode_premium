import java.util.Arrays;

public class ReverseAString {
     public static void StringR(String str )
     {
          char[] arr=str.toCharArray();
          int i=0;
          int j=arr.length-1;
          while(i<j)
          {
               char temp=arr[i];
               arr[i]=arr[j];
               arr[j]=temp;
               i++;
               j--;
          }
          System.out.println(Arrays.toString(arr));
          String strr= String.valueOf(arr);
          System.out.println(strr);
     }
     public static void main(String[] args) 
     {
          String str = "hello";
          StringR(str);
     }
}
