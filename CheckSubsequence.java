public class CheckSubsequence {

     public boolean Subsequence(String str1, String str2)
    {

        
        return false;
    }
 
     public static void main(String[] args) {
 
         CheckSubsequence s = new CheckSubsequence();
 
         String str1 = "abc";
         String str2 = "ahbgdc";
 
         boolean Final = s.Subsequence(str1, str2);
 
         System.out.println("Answer is " + Final);
     }
 }