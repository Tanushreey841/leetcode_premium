public class Removeduplicatesfromsortedarray {

     public static void Removeduplicates(int arr[])
     {
          int i=0;
          int j=0;
          for(int k=0;k<arr.length;k++)
          {
               if(arr[i]==arr[j])
               {
                    j++;
               }
               else
               {
                    System.out.print(arr[i]+",");
                    i=j;
               
               j++;
               }
                    
               
          }
          System.out.print(arr[i]);

     }
     public static void main(String[] args) {
          int arr[]={1,1,1,2,2,2,3,4,5,6,6,7};
          Removeduplicates(arr);
     }
     
}
