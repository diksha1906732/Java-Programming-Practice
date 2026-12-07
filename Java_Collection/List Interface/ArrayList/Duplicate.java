import java.util.ArrayList;

public class Duplicate{
    public static void main(String[] args){
        ArrayList<Integer> List = new ArrayList<>();

        List.add(100);
        List.add(200);
        List.add(300);
        List.add(400);
        List.add(500);
        List.add(600);
        List.add(700);
        List.add(800);
        List.add(900);
        List.add(1000);
        List.add(100);
        List.add(400);
        List.add(100);
        List.add(400);
        List.add(300);
        List.add(100);
        List.add(500);
        List.add(500);
        List.add(1000);
        List.add(200);
        List.add(100);

        //System.out.println(List);

        ArrayList<Integer> unique = new ArrayList<>();

        for (int i = 0; i < List.size(); i++) {

            boolean found = false;

            for (int j = 0; j < unique.size(); j++) {

                if (List.get(i).equals(unique.get(j))) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                unique.add(List.get(i));
            }
        }
        System.out.println("Original List: " + List);
        System.out.println("After Removing Duplicates: " + unique);

    }
}