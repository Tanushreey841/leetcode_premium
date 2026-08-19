public class CheckWhetherAStringIsAPalindrome {
     public boolean  WhetherAStringIsAPalindrome(String str)
     {
          char arr[]=str.toCharArray();
          int start=0;
          int end=arr.length-1;
          while(start<end)
          {
               if(arr[start]!=arr[end])
               {
                    return false;
               }
               start++;
               end--;
          }
               return true;
     }
    public static void main(String[] args) {
     String str="radare";
     CheckWhetherAStringIsAPalindrome w=new CheckWhetherAStringIsAPalindrome();
     boolean ans=w.WhetherAStringIsAPalindrome(str);
     if(ans==true)
     {
          System.out.println("String is Palindrome");
     }
     else
     {
          System.out.println("String is not  Palindrome");

     }
    } 
}
