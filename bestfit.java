import java.util.Scanner;
public class bestfit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of memory blocks: ");
        int totalBlocks = input.nextInt();
        int[] blockSizes = new int[totalBlocks];
        boolean[] blockStatus = new boolean[totalBlocks];
                for (int i = 0; i < totalBlocks; i++) {
            System.out.print("Block " + (i + 1) + " size: ");
            blockSizes[i] = input.nextInt();
        }
        System.out.print("\nEnter the number of processes: ");
        int totalProcesses = input.nextInt();
        int[] processSizes = new int[totalProcesses];
        int[] allocation = new int[totalProcesses];
        for (int i = 0; i < totalProcesses; i++) {
            System.out.print("Process " + (i + 1) + " size: ");
            processSizes[i] = input.nextInt();
            allocation[i] = -1;
        }
        for (int p = 0; p < totalProcesses; p++) {
            int bestIndex = -1;
            int smallestFit = Integer.MAX_VALUE;
            for (int b = 0; b < totalBlocks; b++) {
                if (!blockStatus[b] && blockSizes[b] >= processSizes[p]) {
                    int remainingSpace = blockSizes[b] - processSizes[p];
                    if (remainingSpace < smallestFit) {
                        smallestFit = remainingSpace;
                        bestIndex = b;
                    }
                }
            }
            if (bestIndex != -1) {
                allocation[p] = bestIndex;
                blockStatus[bestIndex] = true;
            }
        }
        System.out.println("\nAllocation Results:");
        for (int i = 0; i < totalProcesses; i++) {
            if (allocation[i] != -1) {
                System.out.println("Process " + (i + 1) + " (Size: " + processSizes[i] + 
                                   ") -> Block " + (allocation[i] + 1));
            } else {
                System.out.println("Process " + (i + 1) + " (Size: " + processSizes[i] + 
                                   ") -> Not Allocated");
            }
        }
        input.close();
    }
}
