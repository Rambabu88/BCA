import java.util.Scanner;
class srtncpu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of processes: ");
        int numberOfProcesses = input.nextInt();
        int[] arrivalTimes = new int[numberOfProcesses];
        int[] burstTimes = new int[numberOfProcesses];
        int[] remainingTimes = new int[numberOfProcesses];
        int[] completionTimes = new int[numberOfProcesses];
        int[] turnaroundTimes = new int[numberOfProcesses];
        int[] waitingTimes = new int[numberOfProcesses];
        for (int i = 0; i < numberOfProcesses; i++) {
            System.out.print("Process " + (i + 1) + " Arrival Time: ");
            arrivalTimes[i] = input.nextInt();
            System.out.print("Process " + (i + 1) + " Burst Time: ");
            burstTimes[i] = input.nextInt();
            remainingTimes[i] = burstTimes[i];
        }
        int currentTime = 0,completedProcesses = 0;
        double totalTurnaround = 0, totalWaiting = 0;
        while (completedProcesses < numberOfProcesses) {
            int shortestJobIndex = -1;
            int minRemainingTime = Integer.MAX_VALUE;
            for (int i = 0; i < numberOfProcesses; i++) {
                if (arrivalTimes[i] <= currentTime && remainingTimes[i] > 0 && remainingTimes[i] < minRemainingTime) {
                    minRemainingTime = remainingTimes[i];
                    shortestJobIndex = i;
                }
            }
            if (shortestJobIndex == -1) {
                currentTime++;
                continue;
            }
            remainingTimes[shortestJobIndex]--;
            currentTime++;
            if (remainingTimes[shortestJobIndex] == 0) {
                completionTimes[shortestJobIndex] = currentTime;
                turnaroundTimes[shortestJobIndex] = completionTimes[shortestJobIndex] - arrivalTimes[shortestJobIndex];
                waitingTimes[shortestJobIndex] = turnaroundTimes[shortestJobIndex] - burstTimes[shortestJobIndex];
                totalTurnaround += turnaroundTimes[shortestJobIndex];
                totalWaiting += waitingTimes[shortestJobIndex];
                completedProcesses++;
            }
        }
        float averageTurnaround = (float) totalTurnaround / numberOfProcesses;
        float averageWaiting = (float) totalWaiting / numberOfProcesses;
        System.out.println("\nProcess\tArrival\tBurst\tCompletion\tTurnaround\tWaiting");
        for (int i = 0; i < numberOfProcesses; i++) {
            System.out.printf("%d\t%d\t%d\t%d\t\t%d\t\t%d\n",
                    i + 1, arrivalTimes[i], burstTimes[i], completionTimes[i], turnaroundTimes[i], waitingTimes[i]);
        }
        System.out.printf("\nAverage Turnaround Time: %.2f\n", averageTurnaround);
        System.out.printf("Average Waiting Time: %.2f\n", averageWaiting);
        input.close();
    }
}
