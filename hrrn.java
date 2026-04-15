import java.util.Scanner;
class hrrn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of processes: ");
        int n = sc.nextInt();
        int[] arrivalTime = new int[n];
        int[] burstTime = new int[n];
        int[] waitingTime = new int[n];
        int[] turnaroundTime = new int[n];
        int[] completionTime = new int[n];
        double totalTurnaroundTime = 0, totalWaitingTime = 0;
        boolean[] isCompleted = new boolean[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Process " + (i + 1) + " Arrival Time: ");
            arrivalTime[i] = sc.nextInt();
            System.out.print("Process " + (i + 1) + " Burst Time: ");
            burstTime[i] = sc.nextInt();
        }
        int currentTime = 0, completed = 0;
        while (completed < n) {
            int highestRrIndex = -1;
            double highestRr = -1;
            for (int i = 0; i < n; i++) {
                if (!isCompleted[i] && arrivalTime[i] <= currentTime) {
                    double responseRatio = ((currentTime - arrivalTime[i]) + burstTime[i]) / (double) burstTime[i];
                    if (responseRatio > highestRr) {
                        highestRr = responseRatio;
                        highestRrIndex = i;
                    }
                }
            }
            if (highestRrIndex == -1) {
                currentTime++;
                continue;
            }
            currentTime += burstTime[highestRrIndex];
            completionTime[highestRrIndex] = currentTime;
            turnaroundTime[highestRrIndex] = completionTime[highestRrIndex] - arrivalTime[highestRrIndex];
            waitingTime[highestRrIndex] = turnaroundTime[highestRrIndex] - burstTime[highestRrIndex];
            totalTurnaroundTime += turnaroundTime[highestRrIndex];
            totalWaitingTime += waitingTime[highestRrIndex];
            isCompleted[highestRrIndex] = true;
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
