class Node {
    int data;
    Node next;
    Node(int data) {
        this.data = data;
    }
}
public class noded{
    public static void main(String[]args) {
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);
        head.next.next.next.next = new Node(50);
        head.next.next.next.next.next = new Node(60);
        head.next.next.next.next.next.next = new Node(70);
        head.next.next.next.next.next.next.next = new Node(80);

        Node temp = head;
        while(temp != null) {
            System.out.println(temp.data+"");
            temp = temp.next;
        }
    }
}