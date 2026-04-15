import java.util.Scanner;
public class sstfdisk {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of disk requests: ");
        int numRequests = scanner.nextInt();
        int[] requests = new int[numRequests];
        System.out.println("Enter the disk sequence");
        for (int i = 0; i < numRequests; i++) {
            requests[i] = scanner.nextInt();
        }
        System.out.print("Enter the initial head position: ");
        int initialPosition = scanner.nextInt();
        boolean[] visited = new boolean[numRequests];
        int totalMovement = 0;
        int currentPosition = initialPosition;
        System.out.println("Sequence of disk head movements:");
        for (int i = 0; i < numRequests; i++) {
            int closestIndex = -1;
            int shortestDistance = Integer.MAX_VALUE;
            for (int j = 0; j < numRequests; j++) {
                if (!visited[j]) {
                    int distance = Math.abs(currentPosition - requests[j]);
                    if (distance < shortestDistance) {
                        shortestDistance = distance;
                        closestIndex = j;
                    }
                }
            }
            visited[closestIndex] = true;
            System.out.println("Moving from " + currentPosition + " to " + requests[closestIndex]);
            totalMovement += shortestDistance;
            currentPosition = requests[closestIndex];
        }
        System.out.println("Total head movement: " + totalMovement);
    }
}
