import java.util.ArrayList;

public class strings {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Santhosh");
        names.add("Naveen");
        names.add("Suhail");
        names.add("Harish");
        names.add("Goudam");

        System.out.println("Initial names: " + names);

        names.remove("Suhail");
        System.out.println("Remaining names: " + names);

        names.add(2, "Rahul");
        System.out.println("Name at index 2: " + names.get(2));
        System.out.println("Final names: " + names);
    }
}