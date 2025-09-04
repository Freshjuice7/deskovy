import java.util.Random;

public class Utils {
    public static void vypisPomalene(String text) {
        Random rnd = new Random();
        for (char c : text.toCharArray()) {
            System.out.print(c);
            System.out.flush();
            try {
                Thread.sleep(50 + rnd.nextInt(100)); // náhodné zpoždění 40–80ms
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println();
    }
}