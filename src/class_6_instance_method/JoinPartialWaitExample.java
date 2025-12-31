package class_6_instance_method;

public class JoinPartialWaitExample {
    public static void main(String[] args) throws InterruptedException {
        Thread threadA = new Thread(()->{
            for (int i = 1; i<4; i++) {
                System.out.println(i);
            }
        });

        Thread thread2 = new Thread(()->{

            System.out.println("thread 2 running");
            for (int i = 4; i<7; i++) {
                System.out.println(i);
            }

        });

        Thread thread3 = new Thread(()->{
            for (int i = 7; i<10; i++) {
                System.out.println(i);
            }
        });

        Thread thread4 = new Thread(()->{
            for (int i = 10; i<13; i++) {
                System.out.println(i);
            }
        });
        threadA.start();
        thread2.start();
        thread3.start();
        thread4.start();
        threadA.join();
        thread2.join();
        System.out.println("Main continues, even if T3 and T4 are still running.");
    }
}
