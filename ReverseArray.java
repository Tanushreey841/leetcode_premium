import java.util.Arrays;

public class ReverseArray {
     public static void reverse(int arr[] ) 
     {
          int i=0;
          int j=arr.length-1;
          System.out.println("arr.length= "+ arr.length);
          System.out.println("arr.length-1 "+ (arr.length-1));
          while(i<j)
          {
               System.out.println("i is "+ i );
               System.out.println("j is "+ j);
               int temp=arr[i];
               arr[i]=arr[j];
               arr[j]=temp;
               i++;
               j--;
          }
          System.out.println(Arrays.toString(arr));
     }
     public static void main(String[]args)
     {
          int arr[]={1,2,3,4,5};
          reverse(arr);
     }
}
