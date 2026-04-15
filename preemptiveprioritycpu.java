import java.util.Scanner;
class preemptiveprioritycpu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of processes: ");
        int processCount = input.nextInt();
        int[] arrivalTimes = new int[processCount];
        int[] burstTimes = new int[processCount];
        int[] remainingTimes = new int[processCount];
        int[] priorities = new int[processCount];
        int[] completionTimes = new int[processCount];
        int[] turnaroundTimes = new int[processCount];
        int[] waitingTimes = new int[processCount];
        boolean[] isCompleted = new boolean[processCount];
        for (int i = 0; i < processCount; i++) {
            System.out.print("Process " + (i + 1) + " Arrival Time: ");
            arrivalTimes[i] = input.nextInt();
            System.out.print("Process " + (i + 1) + " Burst Time: ");
            burstTimes[i] = input.nextInt();
            remainingTimes[i] = burstTimes[i];
            System.out.print("Process " + (i + 1) + " Priority : ");
            priorities[i] = input.nextInt();
        }
        int currentTime = 0,completedProcesses = 0;
        double totalTurnaround = 0,totalWaiting = 0;
        while (completedProcesses < processCount) {
            int highestPriorityIndex = -1;
            int highestPriority = Integer.MAX_VALUE;
            for (int i = 0; i < processCount; i++) {
                if (!isCompleted[i] && arrivalTimes[i] <= currentTime && remainingTimes[i] > 0 && priorities[i] < highestPriority) {
                    highestPriority = priorities[i];
                    highestPriorityIndex = i;
                }
            }
            if (highestPriorityIndex == -1) {
                currentTime++;
                continue;
            }
            remainingTimes[highestPriorityIndex]--;
            currentTime++;
            if (remainingTimes[highestPriorityIndex] == 0) {
                completionTimes[highestPriorityIndex] = currentTime;
                turnaroundTimes[highestPriorityIndex] = completionTimes[highestPriorityIndex] - arrivalTimes[highestPriorityIndex];
                waitingTimes[highestPriorityIndex] = turnaroundTimes[highestPriorityIndex] - burstTimes[highestPriorityIndex];
                totalTurnaround += turnaroundTimes[highestPriorityIndex];
                totalWaiting += waitingTimes[highestPriorityIndex];
                isCompleted[highestPriorityIndex] = true;
                completedProcesses++;
            }
        }
        float averageTurnaround = (float) totalTurnaround / processCount;
        float averageWaiting = (float) totalWaiting / processCount;
        System.out.println("\nProcess\tArrival\tBurst\tPriority\tCompletion\tTurnaround\tWaiting");
        for (int i = 0; i < processCount; i++) {
            System.out.printf("%d\t%d\t%d\t%d\t\t%d\t\t%d\t\t%d\n",
                    i + 1, arrivalTimes[i], burstTimes[i], priorities[i], completionTimes[i], turnaroundTimes[i], waitingTimes[i]);
        }
        System.out.printf("\nAverage Turnaround Time: %.2f\n", averageTurnaround);
        System.out.printf("Average Waiting Time: %.2f\n", averageWaiting);
        input.close();
    }
}
