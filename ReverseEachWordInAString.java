public class ReverseEachWordInAString {
     public static void   EachWordInAString(String str)
     {
          String arr[]=str.split(" ");
          String Final="";
          for(int i=0;i<arr.length;i++)
          {
               char arr2[]=arr[i].toCharArray();
               // String st=arr2[i];
               int start=0;
               int end=arr2.length-1;
               while(start<end)
               {
                    char temp=arr2[start];
                    arr2[start]=arr2[end];
                    arr2[end]=temp;
                    start++;
                    end--;
               }
               String reverse_string =new String(arr2); 
               System.out.println("reverse_string is "+ reverse_string);
               arr[i]=reverse_string;
          }
          Final=String.join(" ",arr);
          System.out.println("string is "+ Final);
     }
     public static void main(String[] args) {

          String str="hello my name is tanushree";
          EachWordInAString(str);
     }
}
