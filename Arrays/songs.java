import java.util.LinkedList;

public class songs{
    public static void main(String[] args) {
        LinkedList<String> Song = new LinkedList<>();
        Song.add("Song 1");
        Song.add("Song 2");
        Song.add("Song 3");
        Song.add("Song 4");
        Song.add("Song 5");

        System.out.println("Initial songs: " + Song);
        Song.remove("Song 4");
        System.out.println("Remaining songs: " + Song);
        Song.set(3, "Song 6");
        System.out.println("Index 2: " + Song.get(2));
        System.out.println("Final total songs: " + Song);
    }
}