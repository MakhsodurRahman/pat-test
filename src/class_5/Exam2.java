package class_5;

public class Exam2 {
    public static void main(String[] args) {
        System.out.println(Thread.currentThread().getName());
        Thread thread = new Thread(()->{
            System.out.println(Thread.currentThread().getName());
        });
        thread.start();
        System.out.println(thread.getName());

        System.out.println(Thread.activeCount());
    }
}
