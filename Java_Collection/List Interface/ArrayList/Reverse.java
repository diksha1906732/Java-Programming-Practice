import java.util.ArrayList;

public class Reverse{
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

        System.out.println("Originial ArrayList:" +List);

        System.out.println("Reverse ArrayList:");
        for(int i = List.size()-1; i>=0; i--){
            System.out.println(List.get(i));
        }

    }
}