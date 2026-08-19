public class Findsecondlargestelement {
     public static void secondlargestelement(int arr[])
     {
          int max=Integer.MIN_VALUE;
          int smax=Integer.MIN_VALUE;
          for(int i=0;i<arr.length;i++)
          {
               if(arr[i]>max)
               {
                    smax=max;
                    max=arr[i];
                    
               }
               if(arr[i]<max && arr[i]!=max && arr[i]>smax)
               {
                    smax=arr[i];
               }
          }
          System.out.println("max is "+max+" smax is "+ smax);
     }
     public static void main(String[] args)
     {
          int arr[]={20, 10, 30};
          secondlargestelement(arr);
     }
}
