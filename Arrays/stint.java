import java.util.ArrayList;
public class stint {
    public static void main(String[] args) {
        ArrayList<Object> mixList = new ArrayList<>();
        mixList.add(10);
        mixList.add("Santhosh");
        mixList.add(25);
        mixList.add("Naveen");
        mixList.add("Suhail");
        mixList.add(100);
        mixList.add("Harish");

        System.out.println("Initial mixed list: " + mixList);

        mixList.remove("Suhail");
        mixList.add(2, "Rahul");
        System.out.println("Mixed list after changes: " + mixList);

        System.out.println("Names in list:");
        for (Object obj : mixList) {
            if (obj instanceof String) {
                System.out.println(obj);
            }
        }
    }
}