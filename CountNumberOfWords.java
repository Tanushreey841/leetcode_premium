public class CountNumberOfWords {
     public static void NumberOfWords(String str)
     {
          String s[]=str.split(" ");
          System.out.println("no of words is "+(s.length-1));
     }
     public static void main(String[] args) {
          String str=" hello world my name is tanushree";
          NumberOfWords(str);
     }
}
