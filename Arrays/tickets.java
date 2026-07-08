import java.util.LinkedList;

public class tickets {
    public static void main(String[] args) {
        LinkedList<String> ticket = new LinkedList<>();
        ticket.add("Passenger 1");
        ticket.add("Passenger 2");
        ticket.add("Passenger 3");
        ticket.add("Passenger 4");
        ticket.add("Passenger 5");

        System.out.println("Current tickets: " + ticket);
        ticket.remove("Passenger 4");
        System.out.println("Remaining tickets: " + ticket);
        ticket.set(2, "Passenger 6");
        System.out.println("Index ticket 2: " + ticket.get(2));
        System.out.println("Final tickets: " + ticket);
    }
}