import java.util.*;

public class MajorityElement2 {
     public static void Element(int arr[]) {
          ArrayList<Integer> list = new ArrayList<>();
          int count1 = 0;
          int count2 = 0;
          int n = (arr.length) / 3;
          int ans[] = new int[arr.length / 2];
          int num1 = 0;
          int num2 = 0;

          for (int i = 0; i < arr.length; i++) {

               if (arr[i] == num1) {
                    count1++;
               } else if (arr[i] == num2) {
                    count2++;
               } else if (count1 == 0) {
                    num1 = arr[i];
               } else if (count2 == 0) {
                    num2 = arr[i];
               } else {
                    count1--;
                    count2--;
               }
          }
          int freq1 = 0;
          int freq2 = 0;
          for (int i = 0; i < arr.length; i++) {
               if (num1 == arr[i]) {
                    freq1++;
                    count1=1;
               }

               if (num2 == arr[i]) {
                    freq2++;
                    count2=1;
               }
          }
          int index = 0;
          if (freq1 > n) {
               list.add(num1);
          }
          if (freq2 > n) {
               list.add(num2);
          } else {
               System.out.println("no max element");
          }

          System.out.println(list);

     }

     public static void main(String[] args) {
          int arr[] = { 1, 2, 1, 2, 1, 2, 3,1,1,1,2,2,2,2};
          Element(arr);
     }
}
