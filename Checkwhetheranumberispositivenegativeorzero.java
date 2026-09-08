public class Checkwhetheranumberispositivenegativeorzero {
     public static void negativeorzero(int num)
     {
          if(num>0)
          {
               System.out.println("no is positive");
          }
          else if(num==0)
          {
               System.out.println("no is zero");
          }
          else 
          {
               System.out.println("no is negative");
          }
     }
     public static void main(String[] args) {
          int num=10;
          negativeorzero(num);   
     }
}
