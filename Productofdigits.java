public class Productofdigits 
{
     public static void main(String[] args) 
     {
          int num=123456;
          int prod=1;

          while(num>0)
          {
               prod=prod*(num%10);
               num=num/10;
          }
          System.out.println("product  is "+prod);


     }
}
