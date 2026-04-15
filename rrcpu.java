import java.util.Scanner;
class rrcpu {
        public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of processes: ");
        int numberOfProcesses = input.nextInt();
        System.out.print("Enter quantum time: ");
        int quantumTime = input.nextInt();
        int[] arrivalTimes = new int[numberOfProcesses];
        int[] burstTimes = new int[numberOfProcesses];
        int[] remainingTimes = new int[numberOfProcesses];
        int[] completionTimes = new int[numberOfProcesses];
        for (int i = 0; i < numberOfProcesses; i++) {
            System.out.print("Process " + (i + 1) + " Arrival Time: ");
            arrivalTimes[i] = input.nextInt();
            System.out.print("Process " + (i + 1) + " Burst Time: ");
            burstTimes[i] = input.nextInt();
            remainingTimes[i] = burstTimes[i];
        }
        int currentTime = 0,finishedProcesses = 0;
        float totalTurnaroundTime = 0,totalWaitingTime = 0;
        while (finishedProcesses < numberOfProcesses) {
            boolean processExecuted = false;
            for (int i = 0; i < numberOfProcesses; i++) {
                if (remainingTimes[i] > 0 && arrivalTimes[i] <= currentTime) {
                    processExecuted = true;
                    if (remainingTimes[i] <= quantumTime) {
                        currentTime += remainingTimes[i];
                        remainingTimes[i] = 0;
                        completionTimes[i] = currentTime;
                        finishedProcesses++;
                    } else {
                        currentTime += quantumTime;
                        remainingTimes[i] -= quantumTime;
                    }
                }
            }
            if (!processExecuted) {
                currentTime++;
            }
        }
        System.out.println("\nProcess\tArrival\tBurst\tCompletion\tTurnaround\tWaiting");
        for (int i = 0; i < numberOfProcesses; i++) {
            int turnaroundTime = completionTimes[i] - arrivalTimes[i];
            int waitingTime = turnaroundTime - burstTimes[i];
            totalTurnaroundTime += turnaroundTime;
            totalWaitingTime += waitingTime;
            System.out.printf("%d\t%d\t%d\t%d\t\t%d\t\t%d\n", i + 1, arrivalTimes[i], burstTimes[i], completionTimes[i], turnaroundTime, waitingTime);
        }
        System.out.printf("\nAverage Turnaround Time: %.2f\n", totalTurnaroundTime / numberOfProcesses);
        System.out.printf("Average Waiting Time: %.2f\n", totalWaitingTime / numberOfProcesses);
        input.close();
    }
}
