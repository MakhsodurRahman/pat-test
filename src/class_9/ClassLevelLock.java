package class_9;

class NumberPrinterClassLevelLock {
    // Object-level lock (lock on "this")
    public static synchronized void printEven() {
        for (int i = 2; i <= 10; i += 2) {
            System.out.println(Thread.currentThread().getName() + " - Even: " + i);
           
        }
    }

    // Object-level lock (same lock: "this")
    public static synchronized void printOdd() {
        for (int i = 1; i <= 9; i += 2) {
            System.out.println(Thread.currentThread().getName() + " - Odd: " + i);
        }
    }
}

public class ClassLevelLock {
    public static void main(String[] args) {
        NumberPrinterClassLevelLock printer = new NumberPrinterClassLevelLock();
        NumberPrinterClassLevelLock printer2 = new NumberPrinterClassLevelLock();
        Thread t1 = new Thread(() -> printer.printEven(), "Thread-1");
        Thread t2 = new Thread(() -> printer2.printOdd(), "Thread-2");

        t1.start();
        t2.start();
    }
}
