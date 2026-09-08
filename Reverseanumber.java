public class Reverseanumber 
{
     public static void main(String[] args) 
     {
          int num=123456;
          int rev=0;
          int val=0;

          while(num>0)
          {
               val=num%10;
               rev=rev*10+val;
               num=num/10;
          }
          System.out.println("product  is "+rev);


     }
}
