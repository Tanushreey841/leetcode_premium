import java.util.*;
public class Countoccurrenceofaparticulardigit 
{
     public static void main(String[] args) 
     {
          int k=2;
          int num=122234646;
          int rev=0;
          int count=0;
          // int max=Integer.MIN_VALUE;
          int  val=0;
          while(num>0)
          {
               val=num%10;
               if(val==k)
                    {
                    System.out.println("val is "+val);
                    count++;
               }
               // rev=rev*10+val;
               num=num/10;
          }
System.out.println("first is "+count);
     }
}
