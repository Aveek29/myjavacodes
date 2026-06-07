class MyThread extends Thread {
    private final String threadName; 
    
    MyThread(String name) {
        this.threadName = name;
    }
    
    @Override
    @SuppressWarnings("BusyWait")

    public void run() {
        
        for (int i = 1; i <= 5; i++) {
            System.out.println(threadName + " - Count: " + i);
            try {
                Thread.sleep(500); 
            } catch (InterruptedException e) {
                System.out.println(threadName + " interrupted.");
                Thread.currentThread().interrupt(); 
            }
        }
        System.out.println(threadName + " exiting.");
    }
}

public class Multthread {
    public static void main(String[] args) {
        MyThread thread1 = new MyThread("Thread 1");
        MyThread thread2 = new MyThread("Thread 2");
        
        thread1.start();
        thread2.start();
        
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted.");
            Thread.currentThread().interrupt(); 
        }
        
        System.out.println("Main thread exiting.");
    }
}
