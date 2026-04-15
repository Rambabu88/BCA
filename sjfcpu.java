import java.util.Scanner;
class sjfcpu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of processes: ");
        int numberOfProcesses = input.nextInt();
        int[] arrivalTimes = new int[numberOfProcesses];
        int[] burstTimes = new int[numberOfProcesses];
        int[] completionTimes = new int[numberOfProcesses];
        int[] turnaroundTimes = new int[numberOfProcesses];
        int[] waitingTimes = new int[numberOfProcesses];
        boolean[] isCompleted = new boolean[numberOfProcesses];
        for (int i = 0; i < numberOfProcesses; i++) {
            System.out.print("Process " + (i + 1) + " Arrival Time: ");
            arrivalTimes[i] = input.nextInt();
            System.out.print("Process " + (i + 1) + " Burst Time: ");
            burstTimes[i] = input.nextInt();
            isCompleted[i] = false;
        }
        int currentTime = 0,completedProcesses = 0;
        double totalTurnaround = 0,totalWaiting = 0;
        while (completedProcesses < numberOfProcesses) {
            int minBurstTime = Integer.MAX_VALUE;
            int shortestJobIndex = -1;
            for (int i = 0; i < numberOfProcesses; i++) {
                if (!isCompleted[i] && arrivalTimes[i] <= currentTime && burstTimes[i] < minBurstTime) {
                    minBurstTime = burstTimes[i];
                    shortestJobIndex = i;
                }
            }
            if (shortestJobIndex == -1) {
                currentTime++;
                continue;
            }
            currentTime += burstTimes[shortestJobIndex];
            completionTimes[shortestJobIndex] = currentTime;
            turnaroundTimes[shortestJobIndex] = completionTimes[shortestJobIndex] - arrivalTimes[shortestJobIndex];
            waitingTimes[shortestJobIndex] = turnaroundTimes[shortestJobIndex] - burstTimes[shortestJobIndex];
            totalTurnaround += turnaroundTimes[shortestJobIndex];
            totalWaiting += waitingTimes[shortestJobIndex];
            isCompleted[shortestJobIndex] = true;
            completedProcesses++;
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
