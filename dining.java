import java.util.Scanner;
class dining {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of philosophers: ");
        int n = sc.nextInt();
        Philosopher[] philosophers = new Philosopher[n];
        Fork[] forks = new Fork[n];
        for (int i = 0; i < n; i++) {
            forks[i] = new Fork(i);
        }
        for (int i = 0; i < n; i++) {
            philosophers[i] = new Philosopher(i, forks[i], forks[(i + 1) % n]);
            new Thread(philosophers[i]).start();
        }
        System.out.println("Philosophers are dining. Press Ctrl+C to stop.");
        sc.close();
    }
}
class Fork {
    private final int forkId;
    private boolean isUsed;
    Fork(int id) {
        this.forkId = id;
        this.isUsed = false;
    }
    synchronized void pickUp(int philosopherId) throws InterruptedException {
        while (isUsed) {
            wait();
        }
        isUsed = true;
        System.out.println("Philosopher " + philosopherId + " picked up fork " + forkId);
    }
    synchronized void putDown(int philosopherId) {
        isUsed = false;
        System.out.println("Philosopher " + philosopherId + " put down fork " + forkId);
        notify();
    }
}
class Philosopher implements Runnable {
    private final int philosopherId;
    private final Fork leftFork;
    private final Fork rightFork;
    Philosopher(int id, Fork left, Fork right) {
        this.philosopherId = id;
        this.leftFork = left;
        this.rightFork = right;
    }
    @Override
    public void run() {
        try {
            for (int i = 0; i < 3; i++) { // Limited dining iterations
                think();
                eat();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    private void think() throws InterruptedException {
        System.out.println("Philosopher " + philosopherId + " is thinking.");
        Thread.sleep((long) (Math.random() * 1000));
    }
    private void eat() throws InterruptedException {
        leftFork.pickUp(philosopherId);
        rightFork.pickUp(philosopherId);
        System.out.println("Philosopher " + philosopherId + " is eating.");
        Thread.sleep((long) (Math.random() * 1000));
        leftFork.putDown(philosopherId);
        rightFork.putDown(philosopherId);
    }
}
