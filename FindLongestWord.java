public class FindLongestWord {

     public static void LongestWord(String str)
     {
          String arr[]=str.split(" ");
          int max=0;
          String wd=" ";
          for(int i=0;i<arr.length;i++)
          {
               if(arr[i].length()>max)
               {
                    max=arr[i].length();
                    wd=arr[i];
               }
          }
          System.out.println(" word is "+wd +" and length  is "+max);
     } 
     public static void main(String[] args) {
          String str="I love learning Java";
          LongestWord(str);
     }
}
