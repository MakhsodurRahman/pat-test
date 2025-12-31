package class_13_lock_api;

import java.util.concurrent.locks.ReentrantLock;

public class Main {
    public synchronized static void m(){
        synchronized (Main.class){
            synchronized (Main.class){
                System.out.println("test");
            }
        }
    }
    public static void main(String[] args) {

        new Thread(Main::m).start();
    }
}
