import java.util.Scanner;
class firstfit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of memory blocks: ");
        int numberOfSlots = input.nextInt();
        int[] memorySizes = new int[numberOfSlots];
        boolean[] slotOccupied = new boolean[numberOfSlots];
                for (int i = 0; i < numberOfSlots; i++) {
            System.out.print("Block " + (i + 1) + " size: ");
            memorySizes[i] = input.nextInt();
        }
        System.out.print("\nEnter the number of processes: ");
        int numberOfProcesses = input.nextInt();
        int[] processSizes = new int[numberOfProcesses];
        int[] processAssignments = new int[numberOfProcesses]; 
                for (int i = 0; i < numberOfProcesses; i++) {
            System.out.print("Process " + (i + 1) + " size: ");
            processSizes[i] = input.nextInt();
            processAssignments[i] = -1;
        }
        for (int p = 0; p < numberOfProcesses; p++) {
            for (int s = 0; s < numberOfSlots; s++) {
                if (!slotOccupied[s] && memorySizes[s] >= processSizes[p]) {
                    processAssignments[p] = s;
                    slotOccupied[s] = true; 
                    break;
                }
            }
        }
        System.out.println("\nAllocation Results:");
        for (int i = 0; i < numberOfProcesses; i++) {
            if (processAssignments[i] != -1) {
                System.out.println("Process " + (i + 1) + " (Size: " + processSizes[i] + 
                                   ") -> Slot " + (processAssignments[i] + 1));
            } else {
                System.out.println("Process " + (i + 1) + " (Size: " + processSizes[i] + 
                                   ") -> Not Allocated");
            }
        }
        input.close();
    }
}
