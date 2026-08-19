public class ConvertLowercaseToUppercaseWithoutBuiltInMethod {
     public static void LowercaseToUppercaseWithoutBuiltInMethod (String str)
     {
          char arr[]=str.toCharArray();
          for(int i=0;i<arr.length;i++)
          {
               char ch=arr[i];
               char upper=(char)(ch-32);
               arr[i]=upper;
          }

          System.out.println(arr);
     }
     public static void main(String[] args) {
          String str="java";
          LowercaseToUppercaseWithoutBuiltInMethod(str);
     }
     
}
