
import java.util.Scanner;
import java.util.concurrent.locks.ReentrantReadWriteLock;
public class readerandwriter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of readers: ");
        int numReaders = input.nextInt();
        System.out.print("Enter the number of writers: ");
        int numWriters = input.nextInt();
        SharedData sharedData = new SharedData();
        for (int i = 1; i <= numReaders; i++) {
            int readerId = i;
            new Thread(() -> sharedData.read(readerId)).start();
        }
        for (int i = 1; i <= numWriters; i++) {
            int writerId = i;
            new Thread(() -> sharedData.write(writerId)).start();
        }
    }
}
class SharedData {
    private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
    private int data = 0;
    public void read(int readerId) {
        while (true) {
            lock.readLock().lock();
            try {
                System.out.println("Reader " + readerId + " is reading data: " + data);
                sleepRandom();
            } finally {
                lock.readLock().unlock();
            }
        }
    }
    public void write(int writerId) {
        while (true) {
            lock.writeLock().lock();
            try {
                data++;
                System.out.println("Writer " + writerId + " is writing data: " + data);
                sleepRandom();
            } finally {
                lock.writeLock().unlock();
            }
        }
    }
    private void sleepRandom() {
        try {
            Thread.sleep((int) (Math.random() * 1000));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
