import java.util.Scanner;
public class banker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of processes: ");
        int numProcesses = input.nextInt();
        System.out.print("Enter the number of resources: ");
        int numResources = input.nextInt();
        int[][] max = new int[numProcesses][numResources];
        int[][] allocated = new int[numProcesses][numResources];
        int[][] need = new int[numProcesses][numResources];
        int[] available = new int[numResources];
        System.out.println("Enter the maximum resource matrix:");
        for (int i = 0; i < numProcesses; i++) {
            for (int j = 0; j < numResources; j++) {
                max[i][j] = input.nextInt();
            }
        }
        System.out.println("Enter the allocated resource matrix:");
        for (int i = 0; i < numProcesses; i++) {
            for (int j = 0; j < numResources; j++) {
                allocated[i][j] = input.nextInt();
                need[i][j] = max[i][j] - allocated[i][j];
            }
        }
        System.out.println("Enter the available resources:");
        for (int i = 0; i < numResources; i++) {
            available[i] = input.nextInt();
        }
        if (isSafeState(numProcesses, numResources, need, allocated, available)) {
            System.out.println("The system is in a safe state.");
        } else {
            System.out.println("The system is not in a safe state.");
        }
    }
    public static boolean isSafeState(int numProcesses, int numResources, int[][] need, int[][] allocated, int[] available) {
        boolean[] finished = new boolean[numProcesses];
        int[] work = available.clone();
        System.out.println("Checking system safety...");
        boolean safeSequenceExists = true;
        for (int step = 0; step < numProcesses; step++) {
            boolean found = false;
            for (int i = 0; i < numProcesses; i++) {
                if (!finished[i]) {
                    boolean canAllocate = true;
                    for (int j = 0; j < numResources; j++) {
                        if (need[i][j] > work[j]) {
                            canAllocate = false;
                            break;
                        }
                    }
                    if (canAllocate) {
                        for (int j = 0; j < numResources; j++) {
                            work[j] += allocated[i][j];
                        }
                        finished[i] = true;
                        found = true;
                        System.out.println("Process " + i + " has been completed.");
                        break;
                    }
                }
            }
            if (!found) {
                safeSequenceExists = false;
                break;
            }
        }
        return safeSequenceExists;
    }
}
