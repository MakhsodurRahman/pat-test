package class_7_instance_method;

public class DaemonThreadTest {
    public static void main(String[] args) {
        System.out.println("main start");
        Thread thread = new Thread(()->{
            System.out.println("Parent start");
            Thread thread1 = new Thread(()->{
                System.out.println("child start");
                for (int i = 0; i<100; i++){
                    System.out.println("daemon child thread : "+i);
                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                System.out.println("child end");

            });
            thread1.setDaemon(true);
            thread1.start();
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Parent end");
        });

        thread.start();
        System.out.println("main end");
    }
}
