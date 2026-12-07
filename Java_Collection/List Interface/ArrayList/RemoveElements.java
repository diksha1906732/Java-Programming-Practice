import java.util.ArrayList;

public class RemoveElements {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(50);
        list.add(60);
        list.add(30);
        list.add(80);
        list.add(90);
        list.add(40);

        for (int i = list.size() - 1; i >= 0; i--) {

            if (list.get(i) < 50) {
                list.remove(i);
            }
        }

        System.out.println("Updated List: " + list);
    }
}