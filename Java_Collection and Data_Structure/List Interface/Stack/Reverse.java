import java.util.*;

public class Reverse {
    public static void main(String[] args) {

        Stack<Character> stack = new Stack<>();

        String str = "hello";
        String result = "";

        // Push characters into Stack
        for (int i = 0; i < str.length(); i++) {
            stack.push(str.charAt(i));
        }

        // Pop characters to reverse String
        while (!stack.empty()) {
            result += stack.pop();
        }

        System.out.println("Original String: " + str);
        System.out.println("Reversed String: " + result);
    }
}