public class RemoveAllOccurrencesOfASubstring {

     public static void  AllOccurrencesOfASubstring(String str,String sub)
     {

          String ans=new String (str.replace(sub,""));
          System.out.println(ans);
     }
     public static void main(String[] args) {
          String str = "Java is easy. Java is powerful.";
          String sub = "Java";
          AllOccurrencesOfASubstring(str,sub);

     }
}
