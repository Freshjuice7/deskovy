import java.util.*;

public class Hra {
    private String nazev;
    private int cena;

    static Scanner sc = new Scanner(System.in);

    Hra() {
        System.out.println("Jaký je název");
        this.nazev = sc.nextLine();
        System.out.println("jaká je cena?");
        this.cena = sc.nextInt();
        sc.nextLine();

    }

    public String getNazev() {
        return nazev;
    }

    public void setNazev(String nazev) {
        this.nazev = nazev;
    }

    public int getCena() {
        return cena;
    }

    public void setCena(int cena) {
        this.cena = cena;
    }
}



