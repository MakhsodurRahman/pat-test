package class_9;

class Printer {
    // Object-level lock: synchronized instance method
    public synchronized void printDocument(String docName) {
        System.out.println(Thread.currentThread().getName() + 
                           " started printing: " + docName);
        try {
            Thread.sleep(1000); // simulate printing time
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(Thread.currentThread().getName() + 
                           " finished printing: " + docName);
    }
}

public class PrintShop {
    public static void main(String[] args) {
        Printer printer1 = new Printer();
        Printer printer2 = new Printer();

        // Both threads use the same printer1 object → they will be synchronized
        Thread t1 = new Thread(() -> printer1.printDocument("Doc-A"), "User-1");
        Thread t2 = new Thread(() -> printer1.printDocument("Doc-B"), "User-2");

        // Threads use different objects → they run in parallel
        Thread t3 = new Thread(() -> printer2.printDocument("Doc-C"), "User-3");

        t1.start();
        t2.start();
        t3.start();
    }
}
