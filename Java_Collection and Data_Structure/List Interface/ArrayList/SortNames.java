import java.util.ArrayList;
import java.util.Collections;

public class SortNames {
    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        names.add("Rahul");
        names.add("Amit");
        names.add("Sneha");
        names.add("Rajveer");
        names.add("Bhargavi");
        names.add("Durvansh");
        names.add("Priya");
        names.add("Karan");
        names.add("Diksha");
        names.add("Siya");


        Collections.sort(names);

        System.out.println("Sorted Names: " + names);
    }
}