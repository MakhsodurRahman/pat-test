package class_6_instance_method;

public class JoinMatrixCalculation {
    static int value = 0;
    public static void main(String[] args) throws InterruptedException {
        Thread threadA = new Thread(()->{
            for (int i = 1; i<=5; i++) {
                value += i;
            }
        });

        Thread thread2 = new Thread(()->{
            try {
                threadA.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("thread 2 running");
            for (int i = 4; i<7; i++) {
                System.out.println(i);
            }

            System.out.println("Thread A finished, now Thread B runs.");

        });

        Thread thread3 = new Thread(()->{
            try {
                thread2.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("thread 3 running");
            for (int i = 7; i<10; i++) {
                System.out.println(i);
            }

            System.out.println("Thread 2 finished, now Thread B runs.");

        });
        threadA.start();
        thread2.start();
        thread3.start();
        thread3.join();
        System.out.println("main thread end");

    }
}
