package AbbTech_5ci_HW;

import java.util.Scanner;

public class Tapsiriq_10 {
    public static void main(String[] args){

        // Bank Menyusu - Task 10

        Scanner sc = new Scanner(System.in);
        System.out.println(
                "1 - Balans yoxla\n" +
                        "2 - Pul yatır\n" +
                        "3 - Pul çıxar\n" +
                        "4 - Çıxış");
        System.out.println("\nSeçim edin:");
        int secim = sc.nextInt();

        switch (secim){
            case 1:
                System.out.println("Balansınız: 2584 AZN");
                break;
            case 2:
                System.out.println("Mədaxil ekranı");
                break;
            case 3:
                System.out.println("Çıxarılacaq məbləği qeyd edin");
                break;
            case 4:
                System.out.println("Çıxış edilir");
                break;
            default:
                System.out.println("Yanlış seçim");
        }

    }
}
