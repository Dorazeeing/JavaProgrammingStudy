public class P882_MutualAccess {
    public static Counter cnt = new Counter();

    public static void main(String[] args) throws InterruptedException {
        Runnable task1 = () -> {
            for(int i = 0; i < 1000; i++)
                cnt.increment();
        };

        Runnable task2 = () -> {
            for(int i = 0; i < 1000; i++)
                cnt.decrement();
        };

        Thread thread1 = new Thread(task1);
        Thread thread2 = new Thread(task2);
        thread1.start();
        thread2.start();
        thread1.join();
        thread2.join();
        System.out.println(cnt.getCnt());
    }
}

class Counter {
    int cnt = 0;

    public void increment() {
        cnt++;
    }

    public void decrement() {
        cnt--;
    }

    public int getCnt() {
        return cnt;
    }
}