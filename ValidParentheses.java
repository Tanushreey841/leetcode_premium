import java.util.ArrayDeque;
import java.util.Deque;

class ValidParentheses {

    Deque<Character> q = new ArrayDeque<>();

    public boolean isValid(String str) 
    {
        char arr[] = str.toCharArray();
        // String str = "()[]{}}";
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == '(' || arr[i]=='*') 
            {
                q.addLast(arr[i]);
                System.out.println("q is "+q);
            }
            else
            {
                if(q.isEmpty())
                {
                    return false;
                }
                else
                {
                    // String str = "(*))";
                    if ((arr[i] == ')' && q.peekLast()=='(') 
                        || (arr[i] == ')' && q.peekLast()=='*') 
                     || (arr[i] == '(' && q.peekLast()=='*') 
                    ) 
                    {
                        q.removeLast();
                    }
                    else
                    {
                        return false;
                    }
                }
            }
            System.out.println("q is "+q);
        }
        
        return q.isEmpty();
        
    }


    public static void main(String[] args) {

        ValidParentheses s = new ValidParentheses();

        String str = "(*)";

        boolean Final = s.isValid(str);

        if (Final == false) {
            System.out.println("Parentheses are not valid");
        } else {
            System.out.println("Parentheses are valid");
        }
    }
}