
    import java.util.Scanner;
    class nonpreemptivpriority {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the number of processes: ");
            int n = sc.nextInt();
            int[] arrivalTime = new int[n];
            int[] burstTime = new int[n];
            int[] priority = new int[n];
            int[] completionTime = new int[n];
            int[] turnaroundTime = new int[n];
            int[] waitingTime = new int[n];
            boolean[] isCompleted = new boolean[n];
            for (int i = 0; i < n; i++) {
                System.out.print("Process " + (i + 1) + " Arrival Time: ");
                arrivalTime[i] = sc.nextInt();
                System.out.print("Process " + (i + 1) + " Burst Time: ");
                burstTime[i] = sc.nextInt();
                System.out.print("Process " + (i + 1) + " Priority: ");
                priority[i] = sc.nextInt();
            }
            int currentTime = 0, completed = 0;
            double totalTurnaroundTime = 0, totalWaitingTime = 0;
            while (completed < n) {
                int highestPriorityIndex = -1;
                int highestPriority = Integer.MAX_VALUE;
                for (int i = 0; i < n; i++) {
                    if (!isCompleted[i] && arrivalTime[i] <= currentTime && priority[i] < highestPriority) {
                        highestPriority = priority[i];
                        highestPriorityIndex = i;
                    }
                }
                if (highestPriorityIndex == -1) {
                    currentTime++;
                    continue;
                }
                currentTime += burstTime[highestPriorityIndex];
                completionTime[highestPriorityIndex] = currentTime;
                turnaroundTime[highestPriorityIndex] = completionTime[highestPriorityIndex] - arrivalTime[highestPriorityIndex];
                waitingTime[highestPriorityIndex] = turnaroundTime[highestPriorityIndex] - burstTime[highestPriorityIndex];
                totalTurnaroundTime += turnaroundTime[highestPriorityIndex];
                totalWaitingTime += waitingTime[highestPriorityIndex];
                isCompleted[highestPriorityIndex] = true;
                completed++;
            }
            float avgTurnaroundTime = (float) totalTurnaroundTime / n;
            float avgWaitingTime = (float) totalWaitingTime / n;
            System.out.println("\nProcess\tArrival\tBurst\tPriority\tCompletion\tTurnaround\tWaiting");
            for (int i = 0; i < n; i++) {
                System.out.printf("%d\t%d\t%d\t%d\t\t%d\t\t%d\t\t%d\n",
                        i + 1, arrivalTime[i], burstTime[i], priority[i], completionTime[i], turnaroundTime[i], waitingTime[i]);
            }
            System.out.printf("\nAverage Turnaround Time: %.2f\n", avgTurnaroundTime);
            System.out.printf("Average Waiting Time: %.2f\n", avgWaitingTime);
            sc.close();
        }
    }
       
    
