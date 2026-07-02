import java.util.Random;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class Main {
    static BlockingQueue<String> queA = new ArrayBlockingQueue<>(100);
    static BlockingQueue<String> queB = new ArrayBlockingQueue<>(100);
    static BlockingQueue<String> queC = new ArrayBlockingQueue<>(100);

    public static void main(String[] args) {
        new Thread(() -> {
            String text;
            for (int i = 0; i < 100_000; i++) {
                text = generateText("abc", 10_000);
                try {
                    queA.put(text);
                } catch (InterruptedException e) {
                    return;
                }
                try {
                    queB.put(text);
                } catch (InterruptedException e) {
                    return;
                }
                try {
                    queC.put(text);
                } catch (InterruptedException e) {
                    return;
                }
            }
        }).start();

        new Thread(() -> {
            int maxCount = 0;
            String maxValue = "";
            for (int i = 0; i < 100; i++) {
                try {
                    String value = queA.take();
                    int count = 0;

                    for (int j = 0; j < 10_000; j++) {
                        if (value.charAt(j) == 'a') {
                            count++;
                        }
                    }
                    if (count > maxCount) {
                        maxCount = count;
                        maxValue = value;
                    }
                } catch (InterruptedException e) {
                    return;
                }
            }
            System.out.println("Символ a встретился " +  maxCount + " раз в тексте " + maxValue);
        }).start();

        new Thread(() -> {
            int maxCount = 0;
            String maxValue = "";
            for (int i = 0; i < 100; i++) {
                try {
                    String value = queB.take();
                    int count = 0;

                    for (int j = 0; j < 10_000; j++) {
                        if (value.charAt(j) == 'b') {
                            count++;
                        }
                    }
                    if (count > maxCount) {
                        maxCount = count;
                        maxValue = value;
                    }
                } catch (InterruptedException e) {
                    return;
                }
            }
            System.out.println("Символ b встретился " +  maxCount + " раз в тексте " + maxValue);
        }).start();

        new Thread(() -> {
            int maxCount = 0;
            String maxValue = "";
            for (int i = 0; i < 100; i++) {
                try {
                    String value = queC.take();
                    int count = 0;

                    for (int j = 0; j < 10_000; j++) {
                        if (value.charAt(j) == 'c') {
                            count++;
                        }
                    }
                    if (count > maxCount) {
                        maxCount = count;
                        maxValue = value;
                    }
                } catch (InterruptedException e) {
                    return;
                }
            }
            System.out.println("Символ c встретился " +  maxCount + " раз в тексте " + maxValue);
        }).start();
    }


    public static String generateText(String letters, int length) {
        Random random = new Random();
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < length; i++) {
            text.append(letters.charAt(random.nextInt(letters.length())));
        }
        return text.toString();
    }
}
