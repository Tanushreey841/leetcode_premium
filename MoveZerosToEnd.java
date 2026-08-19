import java.util.Arrays;

public class MoveZerosToEnd {
     public static void MoveZero(int arr[])
     {
          int i=0;
          int index=0;
          System.out.println("entering in loop");
          System.out.println(Arrays.toString(arr));

          while(i<arr.length)
          {
               // int arr[]={0,0,1,0,3,2,0,5,0,6,0,8};

               if(arr[i]!=0)
               {
                    
                    arr[index++]=arr[i];
               }
               i++;
          }


          for(int k=(index);k<arr.length;k++)
          {
               arr[k]=0;
          }
          System.out.println(Arrays.toString(arr));
         
     }
     public static void main(String[] args) {
          int arr[]={0,0,1,0,3,2,0,5,0,6,0,8,9};
          MoveZero(arr);
     }
}
