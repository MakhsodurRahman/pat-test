package class_5;

public class Exam {
    public static void main(String[] args) {

        Thread thread = new Thread(()->{
            for (int i = 0; i<20; i++){
                if(i%2==0){
                    System.out.println(i+" is even");
                }
            }
        });
        thread.start();

        Thread oddThread = new Thread(()->{
            for (int i = 0; i<20; i++){
                if(i%2!=0){
                    System.out.println(i+" is odd");
                }
            }
        });

        oddThread.start();

        Thread timeCount = new Thread(()->{
            for (int i = 0; i<5; i++){
                try {
                    Thread.sleep(1000);
                    System.out.println("Downloading..");
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            System.out.println("Downloading completed");
        });

        timeCount.start();

        Thread threadName = new Thread(()->{

            System.out.println(Thread.currentThread().getName());
            System.out.println(Thread.currentThread().getPriority());
            Thread.currentThread().setPriority(10);
            System.out.println(Thread.currentThread().getPriority());
        });

        threadName.start();
    }
}
