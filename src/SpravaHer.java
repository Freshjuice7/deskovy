
import java.util.*;
public class SpravaHer {
    static Scanner sc = new Scanner(System.in);


    public void zadatHru(ArrayList<Hra> hry){
        hry.add(new Hra());
    }


    public void mazatHru(ArrayList<Hra> hry){
        for(Hra hra : hry){
            System.out.println("Název: " +hra.getNazev()+ " Cena: " +hra.getCena());
        }

        System.out.println("Zadej název hry kterou chceš vymazat");
        String jmeno = sc.nextLine();

        for(Hra hra : hry){
            if(jmeno.equals(hra.getNazev())){
                hry.remove(hra);
            }
        }
    }


    public void vypsatInfo(ArrayList<Hra> hry){
        for(Hra hra : hry){
            System.out.println("Název: " +hra.getNazev()+ " Cena: " +hra.getCena());
        }
    }


    public void seraditPodleNazvu(ArrayList<Hra> hry){
            hry.sort((o1, o2) -> o1.getNazev().compareTo(o2.getNazev()));
        for(Hra hra : hry){
            System.out.println("Název: " +hra.getNazev()+ " Cena: " +hra.getCena());
        }
        System.out.println();
    }


    public void seraditPodleCeny(ArrayList<Hra> hry){
        hry.sort((o1, o2) -> Integer.compare(o1.getCena(), o2.getCena()));
        for(Hra hra : hry){
            System.out.println("Název: " +hra.getNazev()+ " Cena: " +hra.getCena());
        }
        System.out.println();
    }


}
