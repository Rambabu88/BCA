import java.util.Arrays;
import java.util.Scanner;
public class cscandisk {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of disk requests: ");
        int numRequests = scanner.nextInt();
        int[] requests = new int[numRequests];
        System.out.println("Enter the disk sequence ");
        for (int i = 0; i < numRequests; i++) {
            requests[i] = scanner.nextInt();
        }
        System.out.print("Enter the initial head position: ");
        int initialPosition = scanner.nextInt();
        System.out.print("Enter the total number of cylinders: ");
        int totalCylinders = scanner.nextInt();
        Arrays.sort(requests);
        int totalMovement = 0;
        int currentPosition = initialPosition;
        System.out.println("Sequence of disk head movements:");
        for (int i = 0; i < numRequests; i++) {
            if (requests[i] >= currentPosition) {
                System.out.println("Moving from " + currentPosition + " to " + requests[i]);
                totalMovement += Math.abs(currentPosition - requests[i]);
                currentPosition = requests[i];
            }
        }
        if (currentPosition < totalCylinders - 1) {
            System.out.println("Moving from " + currentPosition + " to " + (totalCylinders - 1));
            totalMovement += Math.abs(currentPosition - (totalCylinders - 1));
            currentPosition = 0;
            System.out.println("Moving from " + (totalCylinders - 1) + " to 0");
            totalMovement += (totalCylinders - 1);
        } else {
            currentPosition = 0;
        }
        for (int i = 0; i < numRequests; i++) {
            if (requests[i] < initialPosition) {
                System.out.println("Moving from " + currentPosition + " to " + requests[i]);
                totalMovement += Math.abs(currentPosition - requests[i]);
                currentPosition = requests[i];
            }
        }
        System.out.println("Total head movement: " + totalMovement);
    }
}
