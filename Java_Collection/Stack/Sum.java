import java.util.*;

public class Sum{
    public static void main(String[] args){
        Stack<Integer> s = new Stack<>();

        s.push(10);
        s.push(120);
        s.push(110);
        s.push(103);
        s.push(140);
        s.push(150);

        int sum =0;

        for(int i =0; i<s.size(); i++){
            sum = sum + s.get(i);
        }
        System.out.println("Sum is:" +sum);

    }
}