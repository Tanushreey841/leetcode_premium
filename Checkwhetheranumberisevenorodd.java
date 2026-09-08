public class Checkwhetheranumberisevenorodd {
     public static void  numberisevenorodd(int num)
     {
          if(num%2==0)
          {
               System.out.println("no is even");
          }
          else 
          {
               System.out.println("no is odd");
          }
     }
     public static void main(String[] args) {
          int num=3;
          numberisevenorodd(num);   
     }
}
