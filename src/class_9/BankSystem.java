package class_9;

class TransactionLogger {
    private static int logCounter = 0;

    // Class-level lock (synchronized on class)
    public static synchronized void writeLog(String message) {
        logCounter++;
        System.out.println(Thread.currentThread().getName() + 
                           " writing log " + logCounter + ": " + message);
    }
}

public class BankSystem {
    public static void main(String[] args) {
        Runnable task = () -> {
            for (int i = 0; i < 3; i++) {
                TransactionLogger.writeLog("Transaction processed");
            }
        };

        Thread atm1 = new Thread(task, "ATM-1");
        Thread atm2 = new Thread(task, "ATM-2");

        atm1.start();
        atm2.start();
    }
}
