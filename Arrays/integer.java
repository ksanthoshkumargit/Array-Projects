import java.util.ArrayList;
public class integer {
    public static void main(String [] args) {
        ArrayList<Integer> values = new ArrayList<>();
        values.add(10);
        values.add(20);
        values.add(30);
        values.add(40);
        values.add(50);

        System.out.println("Initial values:"+ values);
        values.remove(1);
        System.out.println("Remaining values:"+ values);
        values.set(6,60);
        System.out.println("Index value 3:"+ values.get(2));
        System.out.println("Final values:"+ values);

    }
}
