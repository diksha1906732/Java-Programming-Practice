import java.util.ArrayList;

public class Count{
    public static void main(String[] args){
        ArrayList<Integer> List = new ArrayList<>();

        List.add(10);
        List.add(20);
        List.add(30);
        List.add(43);
        List.add(40);
        List.add(100);
        List.add(50);
        List.add(89);
        List.add(70);
        List.add(80);
        List.add(90);
        List.add(100);
        List.add(109);
        List.add(100);

        int evenCount = 0;
         int oddCount = 0;

        for(int i=0; i<List.size(); i++){
            if (List.get(i)%2 == 0){
                evenCount++;
            }
            else{
                oddCount++;
            }
        }

        System.out.println("Even Numbers: " + evenCount);
        System.out.println("Odd Numbers: " + oddCount);
    }
}