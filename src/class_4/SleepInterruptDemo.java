package class_4;

public class SleepInterruptDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            System.out.println("Worker: start");
            try {
                for (int i = 1; i <= 5; i++) {
                    System.out.println("Worker: step " + i + " -> sleeping 1s");
                    Thread.sleep(1000); // goes to TIMED_WAITING
                }
                System.out.println("Worker: finished normally");
            } catch (InterruptedException e) {
                System.out.println("Worker: interrupted while sleeping");
                // If you want to propagate the interrupt upwards, re-set the flag:
                // Thread.currentThread().interrupt();
                // cleanup then exit
            }
            System.out.println("Worker: exiting");
        });

        System.out.println("Main: start");
        worker.start();

        Thread.sleep(2500);               // wait ~2.5s (worker will be asleep)
        System.out.println("Main: interrupting worker");
        worker.interrupt();               // interrupts worker's current sleep

        worker.join();
        System.out.println("Main: done");
    }
}
