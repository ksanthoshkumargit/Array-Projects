import java.util.ArrayList;

public class ints {
    public static void main(String[] args) {
        ArrayList<Integer> values = new ArrayList<>();
        values.add(10);
        values.add(20);
        values.add(30);
        values.add(40);
        values.add(50);
        System.out.println("Initial values: " + values);

        values.remove(Integer.valueOf(40));
        System.out.println("Remaining values: " + values);

        values.set(2, 60);
        System.out.println("Index value 2: " + values.get(2));

        System.out.println("Final values: " + values);
    }
}