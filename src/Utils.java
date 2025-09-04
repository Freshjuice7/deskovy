import java.util.Random;

public class Utils {
    public static void vypisPomalene(String text) {
        Random rnd = new Random();
        for (char c : text.toCharArray()) {
            System.out.print(c);
            System.out.flush();
            try {
                Thread.sleep(40 + rnd.nextInt(80)); // náhodné zpoždění 20–100ms
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println();
    }
}