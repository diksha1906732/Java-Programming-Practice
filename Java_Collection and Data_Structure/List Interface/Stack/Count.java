import java.util.*;

public class Count {
    public static void main(String[] args) {

        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(50);
        stack.push(20);
        stack.push(80);
        stack.push(30);

        int evenCount = 0;
        int oddCount = 0;

        for(int i =0;  i<stack.size(); i++){
            int element = stack.get(i);

            if(element % 2 ==0){
                evenCount++;
            }
            else{
                oddCount++;
            }
        }
        System.out.println(evenCount);
        System.out.println(oddCount);
    }
}