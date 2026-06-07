public class Threadpr1 implements Runnable {
    @Override
    public void run() {
        try {
            for (int i = 5; i >= 1; i--) {
                System.out.println(i);
                
            }
        } catch (Exception e) {
            System.out.println("Thread interrupted");
        }
    }

    public static void main(String[] args) {
        Thread t = new Thread(new Threadpr1());
        t.start();
    }
}
