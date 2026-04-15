import java.util.Scanner;
class sjf {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of processes: ");
        int n = sc.nextInt();
        int[] arrivalTime = new int[n];
        int[] burstTime = new int[n];
        int[] completionTime = new int[n];
        int[] turnaroundTime = new int[n];
        int[] waitingTime = new int[n];
        boolean[] isCompleted = new boolean[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Process " + (i + 1) + " Arrival Time: ");
            arrivalTime[i] = sc.nextInt();
            System.out.print("Process " + (i + 1) + " Burst Time: ");
            burstTime[i] = sc.nextInt();
            isCompleted[i] = false;
        }
        int currentTime = 0;
        int completed = 0;
        double totalTurnaroundTime = 0;
        double totalWaitingTime = 0;
        while (completed < n) {
            int minBurstTime = Integer.MAX_VALUE;
            int shortestJobIndex = -1;
            for (int i = 0; i < n; i++) {
                if (!isCompleted[i] && arrivalTime[i] <= currentTime && burstTime[i] < minBurstTime) {
                    minBurstTime = burstTime[i];
                    shortestJobIndex = i;
                }
            }
            if (shortestJobIndex == -1) {
                currentTime++;
                continue;
            }
            currentTime += burstTime[shortestJobIndex];
            completionTime[shortestJobIndex] = currentTime;
            turnaroundTime[shortestJobIndex] = completionTime[shortestJobIndex] - arrivalTime[shortestJobIndex];
            waitingTime[shortestJobIndex] = turnaroundTime[shortestJobIndex] - burstTime[shortestJobIndex];
            totalTurnaroundTime += turnaroundTime[shortestJobIndex];
            totalWaitingTime += waitingTime[shortestJobIndex];
            isCompleted[shortestJobIndex] = true;
            completed++;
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
