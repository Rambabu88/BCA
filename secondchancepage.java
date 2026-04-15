import java.util.LinkedList;
import java.util.Scanner;
public class secondchancepage {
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
        LinkedList<Integer> frames = new LinkedList<>();
        boolean[] referenceBits = new boolean[numFrames];
        int pageFaults = 0,pointer = 0;
        for (int i = 0; i < numPages; i++) {
            int currentPage = pages[i];
            boolean pageFound = false;
            for (int j = 0; j < frames.size(); j++) {
                if (frames.get(j) == currentPage) {
                    pageFound = true;
                    referenceBits[j] = true;
                    break;
                }
            }
            if (!pageFound) {
                pageFaults++;
                while (true) {
                    if (frames.size() < numFrames) {
                        frames.add(currentPage);
                        referenceBits[frames.indexOf(currentPage)] = true;
                        break;
                    } else {
                        if (referenceBits[pointer] == false) {
                            frames.set(pointer, currentPage);
                            referenceBits[pointer] = true;
                            break;
                        } else {
                            referenceBits[pointer] = false;
                            pointer = (pointer + 1) % numFrames;
                        }
                    }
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
