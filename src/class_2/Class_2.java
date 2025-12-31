package class_2;

class Task implements Runnable{

    @Override
    public void run() {
        for (int i = 0; i<10; i++){
            System.out.println("value of i :: "+i);
            System.out.println(Thread.currentThread().getState());
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
public class Class_2 {
    public static void main(String[] args) {
        Thread thread = new Thread(new Task());
        thread.start();
        System.out.println(thread.getState());
    }
}
