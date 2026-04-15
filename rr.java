import java.util.Scanner;
class rr {
    public static void main(String[] args ) {
            Scanner input = new Scanner(System.in);
            System.out.print("Enter the number of processes: ");
        int processCount = input.nextInt();
        System.out.print("Enter quantum time: ");
        int timeSlice = input.nextInt();
        int[] arrive = new int[processCount];
        int[] burst = new int[processCount]; 
        int[] left = new int[processCount];   
        int[] Completion = new int[processCount]; 
        for (int i = 0; i < processCount; i++) {
            System.out.print("Process " + (i + 1) + " Arrival Time: ");
            arrive[i] = input.nextInt();
            System.out.print("Process " + (i + 1) + " Burst Time: ");
            burst[i] = input.nextInt();
            left[i] = burst[i]; 
        }
        int currentTime = 0, finishedCount = 0;
        float totalTAT = 0, totalWT = 0; 
        while (finishedCount < processCount) {
            boolean processRan = false;
            for (int i = 0; i < processCount; i++) {
                if (left[i] > 0 && arrive[i] <= currentTime) {
                    processRan = true;
                    if (left[i] <= timeSlice) {
                        currentTime += left[i];
                        left[i] = 0;
                        Completion[i] = currentTime;
                        finishedCount++;
                    } else {
                        currentTime += timeSlice;
                        left[i] -= timeSlice;
                    }
                }
            }
            if (!processRan) {
                currentTime++;
            }
        }
        System.out.println("\nProcess\tArrive\tBurst\tCompletion\tTurnaround\tWaiting");
        for (int i = 0; i < processCount; i++) {
            int tat = Completion[i] - arrive[i]; 
            int wt = tat - burst[i];       
            totalTAT += tat;
            totalWT += wt;
            System.out.printf("%d\t%d\t%d\t%d\t\t%d\t\t%d\n", i + 1, arrive[i], burst[i], Completion[i], tat, wt);
        }
        System.out.printf("\nAverage Turnaround Time: %.2f\n", totalTAT / processCount);
        System.out.printf("Average Waiting Time: %.2f\n", totalWT / processCount);
        input.close();
    }
}
