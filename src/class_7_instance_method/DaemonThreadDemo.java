package class_7_instance_method;

public class DaemonThreadDemo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("main start");

        Thread mainThread = Thread.currentThread();

        Thread t1 = new Thread(() -> {
            System.out.println("t1 start");

            Thread t1Thread = Thread.currentThread();

            Thread t2 = new Thread(() -> {
                for (int i = 1; i <= 100; i++) {
                    System.out.println(i + ", status for t1: " + t1Thread.getState()
                            + ", status for main: " + mainThread.getState());
                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            });

            t2.setDaemon(true); // make t2 daemon
            t2.start();         // start t2

            try {
                Thread.sleep(10_000); // keep t1 alive for 10 seconds
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            System.out.println("t1 end");
        });

        t1.start();

        Thread.sleep(100); // main sleeps shortly
        System.out.println("main end");
    }
}
