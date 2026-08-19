public class FindLengthOfAStringWithoutUsingLength {
     public int   StringWithoutUsingLength(String str)
     {
          int index=0;
          try
          {
          while(true)
          {
               str.charAt(index);
               {
                    index++;
               }
          }
          // System.out.println();
          
     }
     catch (StringIndexOutOfBoundsException e)
     {
          return index;
     } 
  }

     
     public static void main(String[] args) {
          String str="java";
          FindLengthOfAStringWithoutUsingLength l=new FindLengthOfAStringWithoutUsingLength();
         int op=l.StringWithoutUsingLength(str);
         System.out.println("output is "+op);
     }
}
