public class ReverseTheOrderOfWords {
     public static void  OrderOfWords(String str)
     {
          String arr[]=str.split(" ");
               int  start=0;
               int  end=arr.length-1;
               while(start<end)
               {
                    String temp=arr[start];
                    arr[start]=arr[end];
                    arr[end]=temp;
                    start++;
                    end--;
               }
          String Final=String .join(" ",arr);
          System.out.println(" reverse -> "+ Final );
     }
     public static void main(String[] args) {
          String str="hello my name is tanushree";
          OrderOfWords(str);
     }
}
