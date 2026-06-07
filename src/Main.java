import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


class MyCustomException extends Exception {
    public MyCustomException(String message) {
        super(message);
    }
}




class MyTask implements Runnable {
    @Override
    public void run() {
        try {
            
            if (Math.random() < 0.5) {
                throw new MyCustomException("Exception occurred in task");
            }

            
            Thread.sleep(1000);
            System.out.println("Task completed successfully");
        } catch (InterruptedException e) {
            System.out.println("Task interrupted");
        } catch (MyCustomException e) {
            System.out.println("Custom Exception: " + e.getMessage());
        }
    }
}

public class Main {
    public static void main(String[] args) {
        
        ExecutorService executor = Executors.newFixedThreadPool(3);

        
        for (int i = 0; i < 5; i++) {
            executor.submit(new MyTask());
        }

        
        executor.shutdown();
    }
}
