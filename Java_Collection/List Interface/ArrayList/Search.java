import java.util.*;

public class Search{

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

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

        
        int Search = sc.nextInt();
        System.out.println("Elements you want to search:" + Search);

        boolean found = false;

        for(int i =0; i< List.size(); i++){
            if (List.get(i) == Search){
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println(Search + " is found in the list.");
        } else {
            System.out.println(Search + " is not found in the list.");
        }
    }


}