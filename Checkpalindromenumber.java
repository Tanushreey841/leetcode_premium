public class Checkpalindromenumber 
{
     public static void main(String[] args) 
     {
          int num=12321;
          int num2=num;
          int rev=0;
          int val=0;

          while(num>0)
          {
               val=num%10;
               rev=rev*10+val;
               num=num/10;
          }
          System.out.println("rev is "+rev);
          if(num2==rev)
          {
             System.out.println("number is palindrome");  
          }
          else
          {
               System.out.println("number is not a  palindrome");  

          }


     }
}
