import java.util.HashMap;
import java.util.LinkedList;
import java.util.Scanner;
public class lfupage {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of frames: ");
        int numFrames = scanner.nextInt();
        System.out.print("Enter the number of pages : ");
        int numPages = scanner.nextInt();
        int[] pages = new int[numPages];
        for (int i = 0; i < numPages; i++) {
            pages[i] = scanner.nextInt();
        }
        HashMap<Integer, Integer> pageFrequency = new HashMap<>();
        LinkedList<Integer> frames = new LinkedList<>();
        int pageFaults = 0;
        for (int i = 0; i < numPages; i++) {
            int currentPage = pages[i];
            if (!frames.contains(currentPage)) {
                pageFaults++;
                if (frames.size() < numFrames) {
                    frames.add(currentPage);
                } else {
                    int leastFrequentPage = -1;
                    int minFrequency = Integer.MAX_VALUE;
                    for (int framePage : frames) {
                        int freq = pageFrequency.getOrDefault(framePage, 0);
                        if (freq < minFrequency) {
                            minFrequency = freq;
                            leastFrequentPage = framePage;
                        }
                    }
                    frames.remove((Integer) leastFrequentPage);
                    frames.add(currentPage);
                }
            }
            pageFrequency.put(currentPage, pageFrequency.getOrDefault(currentPage, 0) + 1);
            System.out.print("Frames: ");
            for (int page : frames) {
                System.out.print(page + " ");
            }
            System.out.println();
        }
        System.out.println("Total page faults: " + pageFaults);
    }
}
