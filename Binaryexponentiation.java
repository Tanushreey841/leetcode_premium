public class Binaryexponentiation {
     public static void main(String[] args) {
          int power=10;
          int base=2;
          int result=1;
          while(power>0)
          {
               if(power%2==0)
               {
                    base=base*base;
                    power=power/2;
               }
               else
               {
                    result=result*base;
                    power=power-1;
               }
          }
          System.out.println("result is "+result);
     }
}
