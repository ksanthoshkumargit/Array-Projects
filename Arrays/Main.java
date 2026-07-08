import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int arr [] = new int[5];
        System.out.print("Enter 5 number: ");
        for(int i = 0; i < 5; i++) {
            arr[i] = scanner.nextInt();
        }
        System.out.println("Array elements are");
        for(int i = 0; i < 5; i++) {
            System.out.println(arr[i] + " ");
        
        }
    }
}
