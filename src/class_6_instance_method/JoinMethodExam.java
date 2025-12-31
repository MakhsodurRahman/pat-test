package class_6_instance_method;

public class JoinMethodExam {
    public static void main(String[] args) throws InterruptedException {
        Thread thread = new Thread(()->{
            for (int i = 0; i<3; i++){
                System.out.println("i is : "+i);
            }
        });

        Thread thread2 = new Thread(()->{
            for (int i = 0; i<3; i++){
                System.out.println("i is thread 2 : "+i);
            }
        });
        thread2.start();
        thread.start();
        thread.join();
        thread2.join();
        System.out.println("All threads finished.");
    }
}
