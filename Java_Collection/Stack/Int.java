import java.util.*;

public class Int{
    public static void main(String[] args){

        Stack<Integer> Numbers = new Stack<>();
        

        Numbers.push(45);
        Numbers.push(56);
        Numbers.push(67);
        Numbers.push(78);
        Numbers.push(89);

        System.out.println(Numbers);

        System.out.println(Numbers.peek());
         System.out.println(Numbers.pop());
         System.out.println(Numbers.empty());
          System.out.println(Numbers.size());
         System.out.print(Numbers.search(89));


    }
}