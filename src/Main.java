import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        Parkoviste parkoviste = new Parkoviste();


        Thread vlaknoA = new Thread(()->{
            parkoviste.vjezd((int)(Math.random() * (5-1) + 1));

        });

        Thread vlaknoB = new Thread(()->{
            parkoviste.vyjezd((int)(Math.random() * (5-1) + 1));

        });

        Thread vlaknoC = new Thread(()->{
            System.out.println("Kolik aut má vjet na parkoviště?");
            parkoviste.vjezd(sc.nextInt());

            System.out.println("Kolik aut má vyjet z parkoviště?");
            parkoviste.vyjezd(sc.nextInt());
        });

        vlaknoA.setName("vlaknoA");
        vlaknoB.setName("vlaknoB");
        vlaknoC.setName("vlaknoC");

        vlaknoA.setUncaughtExceptionHandler((t,e)->
                System.out.println("Chyba ve vlákně " + t.getName() + " , zpráva: " + e.getMessage())
        );

        vlaknoB.setUncaughtExceptionHandler((t,e)->
                System.out.println("Chyba ve vlákně " + t.getName() + " , zpráva: " + e.getMessage())
        );

        vlaknoC.setUncaughtExceptionHandler((t,e)->
                System.out.println("Chyba ve vlákně " + t.getName() + " , zpráva: " + e.getMessage())
                );

        vlaknoA.start();
        vlaknoB.start();
        vlaknoC.start();

        try {
            vlaknoA.join();
            vlaknoB.join();
            vlaknoC.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Aktuální počet míst: " + parkoviste.getPocetMist());
    }
}