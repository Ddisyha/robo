import java.util.*;

public class Main {

    public static final Map<Integer, Integer> sizeToFreq = new HashMap<>();

    public static String generateRoute(String letters, int length) {
        Random random = new Random();
        StringBuilder route = new StringBuilder();
        for (int i = 0; i < length; i++) {
            route.append(letters.charAt(random.nextInt(letters.length())));
        }
        return route.toString();
    }

    public static void main(String[] args) throws InterruptedException {

        int threadsCount = 1000;
        Thread[] threads = new Thread[threadsCount];

        for (int i = 0; i < threadsCount; i++) {
            threads[i] = new Thread(() -> {

                String route = generateRoute("RLRFR", 100);

                int rCount = 0;
                for (int j = 0; j < route.length(); j++) {
                    if (route.charAt(j) == 'R') {
                        rCount++;
                    }
                }

                synchronized (sizeToFreq) {
                    sizeToFreq.put(rCount,
                            sizeToFreq.getOrDefault(rCount, 0) + 1);
                }

                System.out.println("Количество R: " + rCount);
            });

            threads[i].start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        int maxFreq = 0;
        int mostFrequentSize = 0;

        for (Map.Entry<Integer, Integer> entry : sizeToFreq.entrySet()) {
            if (entry.getValue() > maxFreq) {
                maxFreq = entry.getValue();
                mostFrequentSize = entry.getKey();
            }
        }

        System.out.println("\nСамое частое количество повторений "
                + mostFrequentSize
                + " (встретилось "
                + maxFreq
                + " раз)");

        System.out.println("Другие размеры:");
        for (Map.Entry<Integer, Integer> entry : sizeToFreq.entrySet()) {
            if (entry.getKey() != mostFrequentSize) {
                System.out.println("- " + entry.getKey()
                        + " (" + entry.getValue() + " раз)");
            }
        }
    }
}