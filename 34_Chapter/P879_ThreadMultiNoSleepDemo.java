public class P879_ThreadMultiNoSleepDemo {
    public static void main(String[] args) {
        Runnable task1 = () -> { // 20 미만 짝수 출력
            for(int i = 0; i < 20; i++)
                if(i % 2 == 0)
                    System.out.print(i + " ");
        };

        Runnable task2 = () -> { // 20 미만 홀수 출력
            for(int i = 0; i < 20; i++)
                if(i % 2 != 0)
                    System.out.print(i + " ");
        };

        Thread th1 = new Thread(task1);
        Thread th2 = new Thread(task2);

        th1.start();
        th2.start();
    }
}