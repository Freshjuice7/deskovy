import jdk.jshell.execution.Util;

import java.util.*;
public class Main {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        ArrayList<Hra> hry = new ArrayList<>();
        SpravaHer hra = new SpravaHer();

        int i = 0;
        while (i == 0) {
            System.out.println("1. Přidání hry");
            System.out.println("2. vymazání hry");
            System.out.println("3. vypsání a seřazení her podle ceny");
            System.out.println("4. vypsání a seřazení her podle názvu");
            System.out.println("5. vypnout program");


            switch (sc.nextInt()) {
                case 1: {
                    hra.zadatHru(hry);
                }
                break;

                case 2: {
                    hra.mazatHru(hry);
                }
                break;

                case 3: {
                    hra.seraditPodleCeny(hry);
                }
                break;

                case 4: {
                    hra.seraditPodleNazvu(hry);
                }
                break;

                case 5: {
                    i=1;
                    Utils.vypisPomalene("System down");
                    Utils.vypisPomalene("Prepearing for nuclear melt down");
                    Utils.vypisPomalene("Melt down in:");
                    Utils.vypisPomalene("3");
                    Utils.vypisPomalene("2");
                    Utils.vypisPomalene("1");
                }
                break;

                default: {

                    System.err.println("špatně! ( ╯°□°）╯︵ ┻━┻");
                }
            }


        }
    }
}

//zadatHru