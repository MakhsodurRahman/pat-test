package class_7_instance_method;

public class AutoSaveExample {
    public static void main(String[] args) {
        Thread autoSave = new Thread(() -> {
            while (true) {
                System.out.println("Auto-saving document...");
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        autoSave.setDaemon(true); // background service
        autoSave.start();

        // Main thread simulating user typing
        for (int i = 1; i <= 5; i++) {
            System.out.println("User typing... " + i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("User closed the editor. Main thread ends.");
    }
}
