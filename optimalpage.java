import java.util.ArrayList;
import java.util.Scanner;
public class optimalpage {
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
        ArrayList<Integer> frames = new ArrayList<>();
        int pageFaults = 0;

        for (int i = 0; i < numPages; i++) {
            int currentPage = pages[i];
            if (!frames.contains(currentPage)) {
                pageFaults++;
                if (frames.size() == numFrames) {
                    int farthest = -1, replaceIndex = -1;
                    for (int j = 0; j < frames.size(); j++) {
                        int framePage = frames.get(j);
                        int nextUse = Integer.MAX_VALUE;
                        for (int k = i + 1; k < numPages; k++) {
                            if (pages[k] == framePage) {
                                nextUse = k;
                                break;
                            }
                        }
                        if (nextUse > farthest) {
                            farthest = nextUse;
                            replaceIndex = j;
                        }
                    }
                    frames.set(replaceIndex, currentPage);
                } else {
                    frames.add(currentPage);
                }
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
