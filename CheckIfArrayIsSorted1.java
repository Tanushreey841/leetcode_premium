public class CheckIfArrayIsSorted1
{
     public static void   ifSorted(int arr[])
{
     // Boolean val=false;
     for(int i=1;i<arr.length;i++)
     {
          if(arr[i-1]>arr[i])
               {
                            System.out.println("array is not   sorted ");
                            return;
               }
               
          
     }
               System.out.println("array is  sorted ");

     // if(!val)
     // {
     //      System.out.println("array is  sorted ");

     // }
     // else
     // {
     //      System.out.println("arr is not sorted ");
     // }
}
     public static void main(String[]args)
     {
          int arr[]={1,2,3,4,1,9};
          ifSorted(arr);
     }
}