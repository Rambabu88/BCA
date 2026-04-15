import java.util.LinkedList;
import java.util.Scanner;
public class lrupage {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); {
        System.out.print("Enter the number of frames: ");
            int numFrames = scanner.nextInt();
            System.out.print("Enter the number of pages: ");
            int numPages = scanner.nextInt();
            int[] pages = new int[numPages];
            for (int i = 0; i < numPages; i++) {
                pages[i] = scanner.nextInt();
            }
            LinkedList<Integer> frames = new LinkedList<>();
            int pageFaults = 0;
            for (int i = 0; i < numPages; i++) {
                int currentPage = pages[i];
                if (!frames.contains(currentPage)) {
                    pageFaults++;
                    if (frames.size() < numFrames) {
                        frames.add(currentPage);
                    } else {
                        frames.removeFirst();
                        frames.add(currentPage);
                    }
                } else {
                    frames.remove((Integer) currentPage);
                    frames.add(currentPage);
                }
                System.out.print("Frames: ");
                for (int page : frames) {
                    System.out.print(page + " ");
                }
                System.out.println();
            }
            System.out.println("Total page faults: " + pageFaults);
        }
    }
}
