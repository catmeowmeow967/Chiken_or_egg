import java.util.concurrent.ThreadLocalRandom;

class ChickenEggDebate {

    private static final int DEBATE_ROUNDS = 10;
    private static final long DELAY_MS = 500L;
    private volatile static String lastArgument = null;

    public static void main(String[] args) throws InterruptedException {

        Thread chickenThread = new Thread(() -> debate("Курица"));
        Thread eggThread = new Thread(() -> debate("Яйцо"));

        chickenThread.start();
        eggThread.start();

        while(chickenThread.isAlive() || eggThread.isAlive()) {
            System.out.println("Спор продолжается..."); // Показываем, что спор ещё идет
            Thread.sleep(100); // Пауза между отображениями состояния
        }

        // Ждём окончательного завершения потоков
        chickenThread.join();
        eggThread.join();

        // Дополнительная короткая задержка для надёжности
        Thread.sleep(10);

        System.out.println("\\nПоследний аргумент: " + lastArgument + "!");
    }

    private static void debate(String argument) {
        for (int round = 0; round < DEBATE_ROUNDS; round++) {
            try {
                Thread.sleep(DELAY_MS + ThreadLocalRandom.current().nextInt(500));

                synchronized(ChickenEggDebate.class) {
                    System.out.println(argument);
                    lastArgument = argument; // Последний сказанный аргумент
                }
            } catch (InterruptedException e) {
                break;
            }
        }
    }
}