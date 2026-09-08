import java.util.Scanner;
public class FindthesumoffirstNnaturalnumbers{
     public static void  Nnaturalnumbers(int num1)
     {
          num1=(num1*(num1+1))/2;
          System.out.println("num1 is "+ num1);

          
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
          Nnaturalnumbers(num1);   
     }
}
