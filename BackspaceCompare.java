import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Queue;

public class BackspaceCompare {

    Deque<Character>q1=new ArrayDeque<>();
    Deque<Character>q2=new ArrayDeque<>();

    public boolean Compare(String str1, String str2) {
        char arr1[] = str1.toCharArray();
        char arr2[] = str2.toCharArray();

        int index1=0;
        int index2=0;

        for (int i = 0; i < arr1.length; i++) {
            // String str1 = "ab#c";
            // String str2 = "ad#c";

            if(!q1.isEmpty() && arr1[i]=='#')
            {
                q1.removeLast();
            }
            else
            {
                q1.add(arr1[i]);
            }

        }
        for (int i = 0; i < arr2.length; i++) 
        {

            
            if(!q2.isEmpty() && arr2[i]=='#')
                {
                    q2.removeLast();
                }
                else
                {
                    q2.add(arr2[i]);
                }
            
        }
        String string1 = "";
        String string2 = "";
        while(!q1.isEmpty())
        {
            string1+=q1.removeFirst(); 
            index1++;
        }

        while(!q2.isEmpty())
            {
                string2+=q2.removeFirst(); 
                index2++;

            }
       
        System.out.println("arr1 is " + string1);
        System.out.println("arr2 is " + string2);

        if (!string1.equals(string2)) {
            return false;
        }

        return true;
    }

    public static void main(String[] args) {

        BackspaceCompare s = new BackspaceCompare();
        // String str1 = "ab##cd##";
        // String str2 = "ad##cefg###";

        String str1 = "jab#c##";
        String str2 = "jad#c##";

        boolean Final = s.Compare(str1, str2);

        if (Final == false) {
            System.out.println("Strings are not equal");
        } else {
            System.out.println("Strings are equal");
        }
    }
}