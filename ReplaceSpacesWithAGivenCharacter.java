import java.util.Arrays;

public class ReplaceSpacesWithAGivenCharacter {
     
     public static void SpacesWithAGivenCharacter(String str, char character)
     {
          char st[]=str.toCharArray();
          for(int i=0;i<st.length;i++)
          {
               if(st[i]==' ')
               {
                    st[i]=character;
               }
          }
          String Final=new String(st);
          System.out.println("answer is "+Final);
     }
     public static void main(String[]args)
     {
        String str= "Java is easy";
        char Character = '@';
        SpacesWithAGivenCharacter(str,Character);

     }
}
