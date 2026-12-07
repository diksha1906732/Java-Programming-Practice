import java.util.*;

public class ValidParenthesis {
    public static void main(String[] args) {

        Stack<Character> stack = new Stack<>();

        String str = "({[()]})";
        boolean isValid = true;

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            }

            else {
                if (stack.isEmpty()) {
                    isValid = false;
                    break;
                }

                char top = stack.peek();

                if ((top == '(' && ch == ')') ||
                    (top == '{' && ch == '}') ||
                    (top == '[' && ch == ']')) {

                    stack.pop();
                }
                else {
                    isValid = false;
                    break;
                }
            }
        }

        if (!stack.isEmpty()) {
            isValid = false;
        }

        System.out.println("Valid Parentheses: " + isValid);
    }
}