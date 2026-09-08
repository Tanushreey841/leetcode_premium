import java.util.Scanner;
public class Swaptwonumberswithoutusingathirdvariable{
     public static void  Swaptwonumber(int num1,int num2)
     {
          // if(num1>num2 && num1>num3)
          // {
          //      System.out.println("no 1 is greater ");
          // }
          // else if(num2>num1 && num2>num3)
          // {
          //      System.out.println("no 2 is greater ");
          // }
          // else
          // {
          //      System.out.println("no 3 is greater");
          // }

          // num1=10
          // num2=7
          num1=num1-num2;//3
          num2=num1+num2;//10
          num1=num2-num1;//7
          System.out.println(num1 +" and"+num2);

          

          
     }
     public static void main(String[] args) {
          Scanner sc=new Scanner(System.in);
          // System.out.println("enter num1");
          // int num=sc.nextInt();

          // System.out.println("enter num2");
          // int num2=sc.nextInt();

          // System.out.println("enter num3");
          // int num3=sc.nextInt();

          int num1=10;
          int num2=7;
          Swaptwonumber(num1,num2);   
     }
}
