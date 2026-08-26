public class RemoveAParticularCharacterFromString {
     public static void  CharacterFromString(String str)
     {
          String  st="a";
          
          String s=new String(str.replace(st,""));
          System.out.println(s);
     }

     public static void main(String[] args) {
          String str="java";
          CharacterFromString(str);
     }
}
