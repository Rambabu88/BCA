import java.util.Scanner;
class fcfscpu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of processes: ");
        int numberOfProcesses = input.nextInt();
        int[] arrivalTimes = new int[numberOfProcesses];
        int[] burstTimes = new int[numberOfProcesses];
        int[] completionTimes = new int[numberOfProcesses];
        int[] turnaroundTimes = new int[numberOfProcesses];
        int[] waitingTimes = new int[numberOfProcesses];
        for (int i = 0; i < numberOfProcesses; i++) {
            System.out.print("Process " + (i + 1) + " Arrival Time: ");
            arrivalTimes[i] = input.nextInt();
            System.out.print("Process " + (i + 1) + " Burst Time: ");
            burstTimes[i] = input.nextInt();
        }
        int currentTime = 0;
        double totalTurnaround = 0,totalWaiting = 0;
        for (int i = 0; i < numberOfProcesses; i++) {
            if (currentTime < arrivalTimes[i]) {
                currentTime = arrivalTimes[i];
            }
            completionTimes[i] = currentTime + burstTimes[i];
            currentTime = completionTimes[i];
            turnaroundTimes[i] = completionTimes[i] - arrivalTimes[i];
            waitingTimes[i] = turnaroundTimes[i] - burstTimes[i];
            totalTurnaround += turnaroundTimes[i];
            totalWaiting += waitingTimes[i];
        }
        float averageTurnaround = (float) totalTurnaround / numberOfProcesses;
        float averageWaiting = (float) totalWaiting / numberOfProcesses;
        System.out.println("\nProcess\tArrival\tBurst\tCompletion\tTurnaround\tWaiting ");
        for (int i = 0; i < numberOfProcesses; i++) {
            System.out.printf("%d\t%d\t%d\t%d\t\t%d\t\t%d\n", i + 1, arrivalTimes[i], burstTimes[i], completionTimes[i], turnaroundTimes[i], waitingTimes[i]);
        }
        System.out.printf("\nAverage Turnaround Time: %.2f\n", averageTurnaround);
        System.out.printf("Average Waiting Time: %.2f\n", averageWaiting);
        input.close();
    }
}
