import java.util.Scanner;
class hrrncpu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of processes: ");
        int processCount = input.nextInt();
        int[] arrivalTimes = new int[processCount];
        int[] burstTimes = new int[processCount];
        int[] waitingTimes = new int[processCount];
        int[] turnaroundTimes = new int[processCount];
        int[] completionTimes = new int[processCount];
        boolean[] isCompleted = new boolean[processCount];
        double totalTurnaround = 0, totalWaiting = 0;
        for (int i = 0; i < processCount; i++) {
            System.out.print("Process " + (i + 1) + " Arrival Time: ");
            arrivalTimes[i] = input.nextInt();
            System.out.print("Process " + (i + 1) + " Burst Time: ");
            burstTimes[i] = input.nextInt();
        }
        int currentTime = 0, completedProcesses = 0;
        while (completedProcesses < processCount) {
            int highestRrIndex = -1;
            double highestResponseRatio = -1;
            for (int i = 0; i < processCount; i++) {
                if (!isCompleted[i] && arrivalTimes[i] <= currentTime) {
                    double responseRatio = ((currentTime - arrivalTimes[i]) + burstTimes[i]) / (double) burstTimes[i];
                    if (responseRatio > highestResponseRatio) {
                        highestResponseRatio = responseRatio;
                        highestRrIndex = i;
                    }
                }
            }
            if (highestRrIndex == -1) {
                currentTime++;
                continue;
            }
            currentTime += burstTimes[highestRrIndex];
            completionTimes[highestRrIndex] = currentTime;
            turnaroundTimes[highestRrIndex] = completionTimes[highestRrIndex] - arrivalTimes[highestRrIndex];
            waitingTimes[highestRrIndex] = turnaroundTimes[highestRrIndex] - burstTimes[highestRrIndex];
            totalTurnaround += turnaroundTimes[highestRrIndex];
            totalWaiting += waitingTimes[highestRrIndex];
            isCompleted[highestRrIndex] = true;
            completedProcesses++;
        }
        float averageTurnaround = (float) totalTurnaround / processCount;
        float averageWaiting = (float) totalWaiting / processCount;
        System.out.println("\nProcess\tArrival\tBurst\tCompletion\tTurnaround\tWaiting");
        for (int i = 0; i < processCount; i++) {
            System.out.printf("%d\t%d\t%d\t%d\t\t%d\t\t%d\n",
                    i + 1, arrivalTimes[i], burstTimes[i], completionTimes[i], turnaroundTimes[i], waitingTimes[i]);
        }
        System.out.printf("\nAverage Turnaround Time: %.2f\n", averageTurnaround);
        System.out.printf("Average Waiting Time: %.2f\n", averageWaiting);
        input.close();
    }
}
