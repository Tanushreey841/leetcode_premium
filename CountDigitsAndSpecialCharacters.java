public class CountDigitsAndSpecialCharacters {
     public static void SpecialCharacters(String s) {
          int character = 0;
               int digit = 0;
               int special = 0;
          for (int i = 0; i < s.length(); i++) {
               char ch = s.charAt(i);
               
               if (!Character.isWhitespace(ch)) {
                    if (Character.isLetter(ch)) {
                         character++;
                    } else if (Character.isDigit(ch)) {
                         digit++;
                    } else {
                         special++;
                    }
               }

          }
          System.out.println("digit is "+digit);
          System.out.println("char is "+character);
          System.out.println("special is "+special);
     }

     public static void main(String[] args) {
          String s = "Java@2026!";
          SpecialCharacters(s);

     }
}
