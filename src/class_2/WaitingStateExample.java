package class_2;

class TaskTest implements Runnable{

    @Override
    public void run() {
        System.out.println("now is i'm going to waiting state ....");
        synchronized (this){
            try {
                this.wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("working finished......");
    }
}
public class WaitingStateExample {
    public static void main(String[] args) throws InterruptedException {

        TaskTest task = new TaskTest();
        Thread thread = new Thread(task);
        thread.start();
        Thread.sleep(1000);
        System.out.println(thread.getState());
        System.out.println("main end");
        synchronized (task){
            task.notify();
        }
    }
}
