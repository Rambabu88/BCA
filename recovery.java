import java.util.Scanner;
public class recovery {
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
        recoverFromDeadlock(numProcesses, numResources, allocated, request, available);
    }
    public static void recoverFromDeadlock(int numProcesses, int numResources, int[][] allocated, int[][] request, int[] available) {
        boolean[] finished = new boolean[numProcesses];
        boolean deadlockExists = true;
        System.out.println("\nStarting Deadlock Recovery...");
        while (deadlockExists) {
            deadlockExists = detectDeadlock(numProcesses, numResources, allocated, request, available, finished);
            if (deadlockExists) {
                System.out.println("Deadlock detected. Attempting recovery...");
                int processToTerminate = findProcessToTerminate(numProcesses, finished, allocated);
                if (processToTerminate == -1) {
                    System.out.println("No process can be terminated. Deadlock cannot be resolved.");
                    break;
                }
                System.out.println("Terminating Process " + processToTerminate + " to recover.");
                releaseResources(processToTerminate, numResources, allocated, available);
                finished[processToTerminate] = true;
            } else {
                System.out.println("No deadlock detected. Recovery complete.");
            }
        }
    }
    public static boolean detectDeadlock(int numProcesses, int numResources, int[][] allocated, int[][] request, int[] available, boolean[] finished) {
        int[] work = available.clone();
        boolean deadlockExists = false;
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
                }
            }
        }
        for (boolean isFinished : finished) {
            if (!isFinished) {
                deadlockExists = true;
                break;
            }
        }
        return deadlockExists;
    }
    public static int findProcessToTerminate(int numProcesses, boolean[] finished, int[][] allocated) {
        for (int i = 0; i < numProcesses; i++) {
            if (!finished[i]) {
                return i;
            }
        }
        return -1;
    }
    public static void releaseResources(int process, int numResources, int[][] allocated, int[] available) {
        for (int i = 0; i < numResources; i++) {
            available[i] += allocated[process][i];
            allocated[process][i] = 0;
        }
    }
}
