public class MajorityElement {
     public static void Element(int arr[]) {
          int count = 0;
          int n = (arr.length) / 2;
          System.out.println(n);
          int num = arr[0];
          
          for (int i = 0; i < arr.length; i++) {

               if (arr[i] == num) {
                    count++;
               }

               else if (count == 0) {
                    num = arr[i];
               }

               else {
                    count--;
               }
          }
          int freq=0;
          for(int i=0;i<arr.length;i++)
          {
               if(num==arr[i])
               {
                    freq++;
               }
          }
          if(freq>n)
          {
               System.out.println("maximum element is "+ num);
          }
          else
          {
               System.out.println("no max element");
          }
          


     }

     public static void main(String[] args) {
          int arr[] = { 1, 2, 2, 3 };
          Element(arr);
     }
}
