package class_6_instance_method;

public class JoinMethod2 {

    public static void main(String[] args) throws InterruptedException {
        Thread threadA = new Thread(()->{
            System.out.println("Working...");
        });

        Thread thread2 = new Thread(()->{
            try {
                threadA.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            System.out.println("Thread A finished, now Thread B runs.");

        });
        thread2.start();
        threadA.start();
        thread2.join();

    }
}
