package class_4;
class TaskSleep implements Runnable{
    @Override
    public void run(){

    }
}
public class SleepAndInterruptedExample {
    static Long value = 0L;
    public static void main(String[] args) throws InterruptedException {
        System.out.println("main start");
        Thread t = new Thread(() -> {
                System.out.println("task start");
                long count = 0;
                Thread tt = Thread.currentThread();
                while (!tt.isInterrupted()){
                    count++;
                }
            System.out.println("the value is : "+count);
        });
        t.start();

        Thread.sleep(3000);
        value = 10L;
        t.interrupt();
        System.out.println("main end");
    }
}
