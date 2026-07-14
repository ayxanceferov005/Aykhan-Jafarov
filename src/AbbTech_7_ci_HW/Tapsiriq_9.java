package AbbTech_7_ci_HW;

import java.util.Scanner;
import java.util.SortedMap;

public class Tapsiriq_9 {
    public static void  main (String[] args){

        // İstifadəçiyə menyu göstər: - Task 9
        // 1) Metr → Fut, 2) Kiloqram → Funt, 3) Selsi → Fahrenheit,
        // 0) Çıxış. İstifadəçi seçim edir, 0-dan fərqli seçimdə
        // 1 ədəd daxil edilir, uyğun düsturla nəticə "Nəticə: X"
        // formatında çap olunur — və menyu yenidən görünür.
        // İstifadəçi 0 seçdikdə "Çıxış edildi" çap edilib proqram bitir.

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n1) Metr → Fut");
            System.out.println("2) Kiloqram → Funt");
            System.out.println("3) Selsi → Fahrenheit");
            System.out.println("0) Çıxış");
            System.out.print("Seçim edin: ");

            int secim = sc.nextInt();

            switch (secim) {
                case 1:
                    System.out.print("Metri daxil edin: ");
                    double metr = sc.nextDouble();
                    System.out.println("Nəticə: " + (metr * 3.28084));
                    break;

                case 2:
                    System.out.print("Kiloqramı daxil edin: ");
                    double kq = sc.nextDouble();
                    System.out.println("Nəticə: " + (kq * 2.20462));
                    break;

                case 3:
                    System.out.print("Selsini daxil edin: ");
                    double selsi = sc.nextDouble();
                    System.out.println("Nəticə: " + (selsi * 9.0 / 5 + 32));
                    break;

                case 0:
                    System.out.println("Çıxış edildi");
                    return;

                default:
                    System.out.println("Yanlış seçim!");
            }
        }
    }
}
