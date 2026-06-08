package lt.viko.eif.eblinkovas;

import java.util.Scanner;

public class ConsoleUI {

    private final Scanner scanner = new Scanner(System.in);

    public void start() {

        System.out.println("Pasirinkite rėžimą:");
        System.out.println("1 - tik raidės");
        System.out.println("2 - ASCII");

        int mode = scanner.nextInt();
        scanner.nextLine();

        Sifravimas sifravimas;

        if (mode == 1) {
            sifravimas = new TikRaides();

        } else {
            sifravimas = new ASCII();
        }


        System.out.println("Įveskite tekstą:");
        String text = scanner.nextLine();

        System.out.println("Įveskite raktą:");
        String key = scanner.nextLine();

        String sifruota = sifravimas.sifruoti(text, key);
        System.out.println("Užšifruotas textas: " + sifruota);

        String issifruota = sifravimas.issifruoti(sifruota, key);
        System.out.println("iššifruotas textas: " + issifruota);


    }
}
