import java.util.Scanner;
public class fcfsdisk {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of disk requests: ");
        int numRequests = scanner.nextInt();
        int[] requests = new int[numRequests];
        System.out.println("Enter the disk sequence");
        for (int i = 0; i < numRequests; i++) {
            requests[i] = scanner.nextInt();}
        System.out.print("Enter the initial head position: ");
        int initialPosition = scanner.nextInt();
        int totalMovement = 0;
        int currentPosition = initialPosition;
        System.out.println("Sequence of disk head movements:");
        for (int i = 0; i < numRequests; i++) {
            System.out.println("Moving from " + currentPosition + " to " + requests[i]);
            totalMovement += Math.abs(currentPosition - requests[i]);
            currentPosition = requests[i];
        }
        System.out.println("Total head movement: " + totalMovement);
    }
}
