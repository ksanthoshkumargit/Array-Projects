import java.util.ArrayList;

public class marks {
    public static void main(String[] args) {
        ArrayList<Integer> mark = new ArrayList<>();
int[] marks = {85, 92, 78, 95, 89, 67};
int highest = marks[0];
for (int score : marks) {
    if (score > highest) highest = score;
}
System.out.println("Highest mark: " + highest);
    }
}