import java.util.Scanner;
class srtn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of processes: ");
        int n = sc.nextInt();
        int[] arrivalTime = new int[n];
        int[] burstTime = new int[n];
        int[] remainingTime = new int[n];
        int[] completionTime = new int[n];
        int[] turnaroundTime = new int[n];
        int[] waitingTime = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Process " + (i + 1) + " Arrival Time: ");
            arrivalTime[i] = sc.nextInt();
            System.out.print("Process " + (i + 1) + " Burst Time: ");
            burstTime[i] = sc.nextInt();
            remainingTime[i] = burstTime[i];
        }
        int currentTime = 0;
        int completed = 0;
        double totalTurnaroundTime = 0;
        double totalWaitingTime = 0;
        while (completed < n) {
            int shortestJobIndex = -1;
            int minRemainingTime = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                if (arrivalTime[i] <= currentTime && remainingTime[i] > 0 && remainingTime[i] < minRemainingTime) {
                    minRemainingTime = remainingTime[i];
                    shortestJobIndex = i;
                }
            }
            if (shortestJobIndex == -1) {
                currentTime++;
                continue;
            }
            remainingTime[shortestJobIndex]--;
            currentTime++;
            if (remainingTime[shortestJobIndex] == 0) {
                completionTime[shortestJobIndex] = currentTime;
                turnaroundTime[shortestJobIndex] = completionTime[shortestJobIndex] - arrivalTime[shortestJobIndex];
                waitingTime[shortestJobIndex] = turnaroundTime[shortestJobIndex] - burstTime[shortestJobIndex];
                totalTurnaroundTime += turnaroundTime[shortestJobIndex];
                totalWaitingTime += waitingTime[shortestJobIndex];
                completed++;
            }
        }
        float avgTurnaroundTime = (float) totalTurnaroundTime / n;
        float avgWaitingTime = (float) totalWaitingTime / n;
        System.out.println("\nProcess\tArrival\tBurst\tCompletion\tTurnaround\tWaiting");
        for (int i = 0; i < n; i++) {
            System.out.printf("%d\t%d\t%d\t%d\t\t%d\t\t%d\n",
                    i + 1, arrivalTime[i], burstTime[i], completionTime[i], turnaroundTime[i], waitingTime[i]);
        }
        System.out.printf("\nAverage Turnaround Time: %.2f\n", avgTurnaroundTime);
        System.out.printf("Average Waiting Time: %.2f\n", avgWaitingTime);
        sc.close();
    }
}
