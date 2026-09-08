import java.util.Scanner;
public class Findthelargestofthreenumbers{
     public static void  largestofthreenumbers(int num1,int num2,int num3)
     {
          if(num1>num2 && num1>num3)
          {
               System.out.println("no 1 is greater ");
          }
          else if(num2>num1 && num2>num3)
          {
               System.out.println("no 2 is greater ");
          }
          else
          {
               System.out.println("no 3 is greater");
          }
     }
     public static void main(String[] args) {
          Scanner sc=new Scanner(System.in);
          System.out.println("enter num1");
          int num=sc.nextInt();

          System.out.println("enter num2");
          int num2=sc.nextInt();

          System.out.println("enter num3");
          int num3=sc.nextInt();
          largestofthreenumbers(num,num2,num3);   
     }
}
