import java.util.HashSet;

public class HappyNumber {

     public  boolean Number(int no,HashSet<Integer>set)
     {
          if (no == 1) {
               System.out.println("no is "+no);
               return true;
           }
           else if(no<1)
           {
               System.out.println("no is "+no+"< than 1");

               return false;
           }
          if(set.contains(no))
          {
               System.out.println("set.contains(no) is  "+no);
               return false;
          }
          set.add(no);
          int digit=0;
          int s=0;
          int sum=0;
          while(no>0)
          {
               digit=no%10;
               System.out.println(digit);
               sum=sum+(digit*digit);
               no=no/10;
          }
         
              
          

          return  Number(sum,set);
        
          
     }
     public static void main(String[] args) {
          HappyNumber n=new HappyNumber();
          int no=191;
          HashSet<Integer>set=new HashSet<>();
          boolean ans=n.Number(no,set);
          if(ans==true)
          {
               System.out.println("no is happy no ");
          }
          else
          {
               System.out.println("no is not happy no ");
          }

     }
}
