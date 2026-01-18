import java.util.Scanner;
import java.util.Random;

public class AdamAsmaca {

    public static void main(String[] args) {

        String[] kelimeler = {
                "java", "bilgisayar", "programlama", "klavye", "ekran"
        };

        Random random = new Random();
        String gizliKelime = kelimeler[random.nextInt(kelimeler.length)];

        char[] gorunenKelime = new char[gizliKelime.length()];
        for (int i = 0; i < gorunenKelime.length; i++) {
            gorunenKelime[i] = '_';
        }

        int can = 6;
        Scanner scanner = new Scanner(System.in);

        while (can > 0 && String.valueOf(gorunenKelime).contains("_")) {

            System.out.print("Harf gir: ");
            char tahmin = scanner.next().toLowerCase().charAt(0);

            boolean dogruMu = false;

            for (int i = 0; i < gizliKelime.length(); i++) {
                if (gizliKelime.charAt(i) == tahmin) {
                    gorunenKelime[i] = tahmin;
                    dogruMu = true;
                }
            }

            if (!dogruMu) {
                can--;
                System.out.println("Yanlış! Kalan can: " + can);
            }

            System.out.println("Kelime: " + String.valueOf(gorunenKelime));
        }

        if (can > 0) {
            System.out.println("Kazandın! Kelime: " + gizliKelime);
        } else {
            System.out.println("Kaybettin! Kelime: " + gizliKelime);
        }

        scanner.close();
    }
}
