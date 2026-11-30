public class Main {
    static class CounterTask implements Runnable {
        private final String label;

        CounterTask(String label) {
            this.label = label;
        }

        @Override
        public void run() {
            for (int i = 1; i <= 3; i++) {
                System.out.println(label + " -> step " + i);
                try {
                    Thread.sleep(150);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }

    public static void main(String[] args) {
        Thread thread1 = new Thread(new CounterTask("PING"));
        Thread thread2 = new Thread(new CounterTask("PONG"));

        System.out.println("GAME START!");
        thread1.start();
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("GAME OVER!");
    }
}
