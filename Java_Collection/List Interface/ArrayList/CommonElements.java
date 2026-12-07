import java.util.ArrayList;

public class CommonElements{
    public static void main(String[] args){
        ArrayList<Integer> List1 = new ArrayList<>();

        List1.add(10);
        List1.add(20);
        List1.add(30);
        List1.add(40);
        List1.add(50);
        List1.add(60);
        List1.add(70);
        List1.add(80);
        List1.add(90);
        List1.add(100);

        ArrayList<Integer> List2 = new ArrayList<>();

        List2.add(23);
        List2.add(20);
        List2.add(45);
        List2.add(78);
        List2.add(50);
        List2.add(90);
        List2.add(70);
        List2.add(67);
        List2.add(11);
        List2.add(0100);

        ArrayList<Integer> common = new ArrayList<>();

        for(int i =0; i<List1.size(); i++){
            for(int j = 0; j<List2.size(); j++){
                if(List1.get(i).equals(List2.get(j))){
                     if (!common.contains(List1.get(i))) {
                        common.add(List1.get(i));
                    } 
                    break;
                }
            }
        }
        System.out.println("Common Elements: " + common);


    }
}