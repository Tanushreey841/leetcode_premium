public class Checkifarrayissorted
{
     public static  void ifSorted(int arr[])
{
     for(int i=0;i<arr.length;i++)
     {
          if(arr[i]>arr[i+1])
               {
                    System.out.println("array is sorted ");
                    
               }
               else
               {
                    System.out.println("array is not  sorted ");

               }
          
     }
}
     public static void main(String[]args)
     {
          int arr[]={5,7,4,2,1,6,8};
          ifSorted(arr);
     }
}