public class ReverseWordsInASentence {
     public static void WordsInASentence(String str)
     {
          String arr[]=str.split(" ");
          for(int i=0;i<arr.length;i++)
          {
               int left=0;
               int right=arr[i].length()-1;
               char ch[]=arr[i].toCharArray();
               while(left<right)
               {
                    char temp=ch[left];
                    ch[left]=ch[right];
                    ch[right]=temp;
                    left++;
                    right--;
               }
               arr[i]=new String(ch);
               
          }
          String s = String.join(" ", arr);
          System.out.println(s);

     }
     public static void main(String[] args) {
          String str="Java is very easy";
          WordsInASentence(str);

     }
}
