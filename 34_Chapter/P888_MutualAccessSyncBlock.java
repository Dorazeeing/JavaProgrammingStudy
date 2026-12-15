public class P888_MutualAccessSyncBlock {
    public static Counter3 cnt = new Counter3();
    public static void main(String[] args) throws InterruptedException{
        Runnable task1 = () -> {
            for(int i = 0; i < 1000; i++)
                cnt.increment();
        };

        Runnable task2 = () -> {
            for(int i = 0; i < 1000; i++) {
                cnt.decrement();
            }
        };

        Thread thread1 = new Thread(task1);
        Thread thread2 = new Thread(task2);
        thread1.start();
        thread2.start();
        thread1.join();
        thread2.join();

        System.out.println(cnt.getCount());
    }
}

class Counter3 {
    int count = 0;
    public void increment() {
        synchronized (this) {
            count++;
        }
    }
    public void decrement() {
        synchronized (this) {
            count--;
        }
    }
    public int getCount() {
        return count;
    }
}