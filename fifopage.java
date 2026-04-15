import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
public class fifopage {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of pages: ");
        int numPages = scanner.nextInt();
        int[] pages = new int[numPages];
        System.out.println("Enter the page reference sequence:");
        for (int i = 0; i < numPages; i++) {
            pages[i] = scanner.nextInt();
        }
        System.out.print("Enter the number of frames: ");
        int numFrames = scanner.nextInt();
        Queue<Integer> frames = new LinkedList<>();
        int pageFaults = 0;
        for (int i = 0; i < numPages; i++) {
            int currentPage = pages[i];
            if (!frames.contains(currentPage)) {
                pageFaults++;
                if (frames.size() == numFrames) {
                    frames.poll();
                }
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
