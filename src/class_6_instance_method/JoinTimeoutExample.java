package class_6_instance_method;

public class JoinTimeoutExample{
    public static void main(String[] args) throws InterruptedException{
        Thread thread = new Thread(()->{
            for (int i = 1; i<11; i++) {
                System.out.println(i);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        thread.start();
        thread.join(3000);
        System.out.println("Main thread timed out, continuing work...");
    }
}
