import java.util.*;
public class Array{
    public static void main(String[] args){
        ArrayList<Integer> List = new ArrayList<>();

        List.add(10);
        List.add(20);
        List.add(30);
        List.add(40);
        List.add(50);
        List.add(60);
        List.add(70);
        List.add(80);
        List.add(90);
        List.add(100);

        System.out.println(List);

        int sum = 0;

        for(int i =0; i< List.size(); i++){
            System.out.println("List Elements are:" + List.get(i));
            sum = sum + List.get(i);
        }
        System.out.println("Sum of Elements is :" + sum);

        System.out.println("Maximum Element in list:" + Collections.max(List));
        System.out.println("Minimum Element in list:" + Collections.min(List));

        

    }
}