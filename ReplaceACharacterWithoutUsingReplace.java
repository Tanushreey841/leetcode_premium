public class ReplaceACharacterWithoutUsingReplace {
     public static void CharacterWithoutUsingReplace(String str,char c)
     {
          StringBuilder sb = new StringBuilder(str);
          for(int i=0;i<str.length();i++)
          {
              
               if( sb.charAt(i)=='a')
               {
                    sb.setCharAt(i, c);
               }
          }
          System.out.println(sb);
     }
     public static void main(String[] args) {
          String str = "banana";
          char c='o';
          CharacterWithoutUsingReplace(str,c);

     }
}
