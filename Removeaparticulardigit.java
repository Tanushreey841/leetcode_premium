import java.util.*;

public class Removeaparticulardigit {
     public static void main(String[] args) {
          int k = 2;
          int num = 122345;
          int rev = 0;
          int ans = 0;
          // int max=Integer.MIN_VALUE;
          int val = 0;
          while (num > 0) {
               val = num % 10;
               if (val!= k) {
                    ans=ans*10+val;
                    num = num / 10;
               }
               else
               {
                    num = num / 10;
               }
               
}
while(ans>0)
{
     num=num*10+(ans%10);
     ans=ans/10;
}
          
          System.out.println("ans is "+num);
     }
}
