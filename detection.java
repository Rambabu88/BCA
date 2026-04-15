import java.util.Scanner;
public class detection {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of processes: ");
        int numProcesses = input.nextInt();
        System.out.print("Enter the number of resources: ");
        int numResources = input.nextInt();
        int[][] allocated = new int[numProcesses][numResources];
        int[][] request = new int[numProcesses][numResources];
        int[] available = new int[numResources];
        System.out.println("Enter the allocated resource matrix:");
        for (int i = 0; i < numProcesses; i++) {
            for (int j = 0; j < numResources; j++) {
                allocated[i][j] = input.nextInt();
            }
        }
        System.out.println("Enter the request resource matrix:");
        for (int i = 0; i < numProcesses; i++) {
            for (int j = 0; j < numResources; j++) {
                request[i][j] = input.nextInt();
            }
        }
        System.out.println("Enter the available resources:");
        for (int i = 0; i < numResources; i++) {
            available[i] = input.nextInt();
        }
        if (detectDeadlock(numProcesses, numResources, allocated, request, available)) {
            System.out.println("Deadlock detected in the system.");
        } else {
            System.out.println("No deadlock detected in the system.");
        }
    }
    public static boolean detectDeadlock(int numProcesses, int numResources, int[][] allocated, int[][] request, int[] available) {
        boolean[] finished = new boolean[numProcesses];
        int[] work = available.clone();
        boolean deadlockExists = false;
        while (true) {
            boolean foundProcess = false;
            for (int i = 0; i < numProcesses; i++) {
                if (!finished[i]) {
                    boolean canAllocate = true;
                    for (int j = 0; j < numResources; j++) {
                        if (request[i][j] > work[j]) {
                            canAllocate = false;
                            break;
                        }
                    }
                    if (canAllocate) {
                        for (int j = 0; j < numResources; j++) {
                            work[j] += allocated[i][j];
                        }
                        finished[i] = true;
                        foundProcess = true;
                    }
                }
            }
            if (!foundProcess) {
                break;
            }
        }
        for (boolean processFinished : finished) {
            if (!processFinished) {
                deadlockExists = true;
                break;
            }
        }
        return deadlockExists;
    }
}
