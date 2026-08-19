public class LongestOnesAfterReplacement {
     //done  with the help of chatgpt 
     //one thing u need to remember is right will movee 
     // without condition and ur work is to shrink window
     //  for that u need to shrink window with the help of 
     // while condition where u are shrinking based on 
     // condtition using left
     public static void OnesAfterReplacement(int arr[],int k)
     {
          int count=0;
          int maxlength=0;
          int Left=0;
          int length=0;
          for(int right=0;right<arr.length;right++)
          {
               //int arr[]={1 ,1 ,0 ,0 ,1 ,1 ,1 ,0 ,1};
               //int arr[]={1 ,1 ,1 ,1 ,1 ,1 ,1 ,0 ,1};               
               if (arr[right]==0)
               {
                    // System.out.println("arr[right] is "+ right);
                    count++;
                    System.out.println("count is at index  "+right+" is  " +count);
          }
            
          
          while(count>k)
          {
               if(arr[Left]==0)
               {
                    System.out.println("count now is "+ count);
                    count--;

               }
               Left++;

          }
     
            length=right-Left+1;
            maxlength=Math.max(maxlength, length);//2,6
        
          
     }
     System.out.println("Max Length is "+ maxlength);
     }

     public static void main(String[] args) {
          int arr[] = { 1, 1, 0, 0, 1, 1, 1, 0, 1 };
          int k = 2;// here k represent no of 0 u can replace with 1
          OnesAfterReplacement(arr, k);
     }
}
