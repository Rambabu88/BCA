import java.util.Scanner; 
class fcfs { 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        System.out.print("Enter the number of processes: "); 
        int n = sc.nextInt(); 
        int[] arrivalTime = new int[n]; 
        int[] burstTime = new int[n]; 
        int[] completionTime = new int[n]; 
        int[] turnaroundTime = new int[n]; 
        int[] waitingTime = new int[n]; 
                for (int i = 0; i < n; i++) { 
            System.out.print("Process " + (i + 1) + " Arrival Time: "); 
            arrivalTime[i] = sc.nextInt(); 
            System.out.print("Process " + (i + 1) + " Burst Time: "); 
            burstTime[i] = sc.nextInt(); 
        } 
        int currentTime = 0; 
        double totalTurnaroundTime = 0; 
        double totalWaitingTime = 0; 
        for (int i = 0; i < n; i++) { 
                       if (currentTime < arrivalTime[i]) { 
                           currentTime = arrivalTime[i]; 
            } 
            completionTime[i] = currentTime + burstTime[i]; 
            currentTime = completionTime[i]; 
            turnaroundTime[i] = completionTime[i] - arrivalTime[i]; 
            waitingTime[i] = turnaroundTime[i] - burstTime[i]; 
            totalTurnaroundTime += turnaroundTime[i]; 
            totalWaitingTime += waitingTime[i]; 
        } 
        float avgTurnaroundTime = (float)totalTurnaroundTime / n; 
        float avgWaitingTime = (float)totalWaitingTime / n; 
        System.out.println("\nProcess\tArrival\tBurst\tCompletion\tTurnaround\tWaiting "); 
        for (int i = 0; i < n; i++) { 
            System.out.printf("%d\t%d\t%d\t%d\t\t%d\t\t%d\n",i + 1, arrivalTime[i], burstTime[i], completionTime[i], 
turnaroundTime[i], waitingTime[i]); 
        } 
        System.out.printf("\nAverage Turnaround Time: %.2f\n", avgTurnaroundTime); 
        System.out.printf("Average Waiting Time: %.2f\n", avgWaitingTime); 
        sc.close(); 
    } 
} 