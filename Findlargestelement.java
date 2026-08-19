public class Findlargestelement
{
     public static void elementCheck(int arr[])
     {
          int max=0;
          for(int i=0;i<arr.length;i++)
          {
               if(arr[i]>max)
               {
                    max=arr[i];
               }
               
          }
          System.out.println("max is  "+ max);

     }
     public static void main(String[]args)
     {
          int arr[]={3,7,9,5,3,7};
          elementCheck(arr);
     }
}