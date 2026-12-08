import java.util.*;

public class Remove {
    public static void main(String[] args) {

        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(50);
        stack.push(20);
        stack.push(80);
        stack.push(30);
        stack.push(100);

        int target = 50;

        Stack<Integer> tempStack = new Stack<>();

        while(!stack.isEmpty()){
            int element = stack.pop();

            if(element != target){
                tempStack.push(element);
            }
        }
        while (!tempStack.isEmpty()) {
            stack.push(tempStack.pop());
        }
        System.out.print(stack);

    }
}