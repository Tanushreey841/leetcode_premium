public class Findmissingnumber {

     public static void missingnumber(int arr[],int n) {
          int count = n*(n+1)/2;          
          System.out.println(count);

         int arrcount=0;
          for (int i = 0; i < arr.length; i++) 
          {
               arrcount+=arr[i];
          }

          int missing=count-arrcount;
          System.out.println("missing is "+ missing);
     }

     public static void main(String[] args) {
          int arr[] = { 1, 2, 3,4,5 };
          int n=6;
          missingnumber(arr,n);
     }
}
