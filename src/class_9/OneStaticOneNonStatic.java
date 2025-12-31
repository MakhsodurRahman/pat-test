package class_9;

class NumberPrinterStaticNonStatic {
    // Object-level lock (lock on "this")
    public  synchronized void printEven() {
        for (int i = 2; i <= 100; i += 2) {
            System.out.println(Thread.currentThread().getName() + " - Even: " + i);
           
        }
    }

    // Object-level lock (same lock: "this")
    public static synchronized void printOdd() {
        for (int i = 1; i <= 1009; i += 2) {
            System.out.println(Thread.currentThread().getName() + " - Odd: " + i);
        }
    }
}

public class OneStaticOneNonStatic {
    public static void main(String[] args) {
        NumberPrinterStaticNonStatic printer = new NumberPrinterStaticNonStatic();
        NumberPrinterStaticNonStatic printer2 = new NumberPrinterStaticNonStatic();
        Thread t1 = new Thread(() -> printer.printEven(), "Thread-1");
        Thread t2 = new Thread(() -> NumberPrinterStaticNonStatic.printOdd(), "Thread-2");

        t1.start();
        t2.start();
    }
}
