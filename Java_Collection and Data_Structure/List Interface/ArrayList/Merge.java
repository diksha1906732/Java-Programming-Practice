import java.util.ArrayList;
public class Merge{
    public static void main(String[] args){
        ArrayList<Integer> List1 = new ArrayList<>();

        List1.add(10);
        List1.add(20);
        List1.add(30);
        List1.add(40);
        List1.add(50);

        ArrayList<Integer> List2 = new ArrayList<>();

        List2.add(60);
        List2.add(70);
        List2.add(80);
        List2.add(90);
        List2.add(100);

         ArrayList<Integer> merged = new ArrayList<>();

        merged.addAll(List1);
        merged.addAll(List2);

        System.out.println("Merged List: " + merged);
    
    }
}