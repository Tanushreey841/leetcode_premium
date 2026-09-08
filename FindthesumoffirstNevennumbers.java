public class FindthesumoffirstNevennumbers {
     public static void evennumbers(int num)
     {
          int ans=0;
          for(int i=1;i<=num;i++)
               if(i%2==0)
                    {
                    {System.out.println("i is "+i );
                    ans=ans+i;
               }
          }


          System.out.println("ans is "+ans);
     }
     public static void main(String[] args) {
          int num=10;
          evennumbers(num);
     }
     
}
