package AbbTech_7_ci_HW;

import java.util.Scanner;

public class Tapsiriq_8 {
    public static void  main (String[] args){

        // Muzey bileti - Task 8
        // Muzey bileti üçün bir nəfərin yaşını daxil et:
        // 0–6 pulsuz, 7–17 arası 2 AZN, 18–60 arası 5 AZN, 61+ 3 AZN.
        // Bir bilet üçün qiyməti çap et. Sonra həmin istifadəçidən neçə
        // bilet aldığını soruş (bütün biletlər eyni yaş kateqoriyasınadır)
        // və ümumi məbləği hesablayıb çap et.

        Scanner sc = new Scanner(System.in);
        System.out.print("Yaşınızı qeyd edin: ");
        int yas = sc.nextInt();
        double qiymet;

        if (yas<=6){
            qiymet = 0;
        } else if (yas<=17){
            qiymet = 2;
        }else if (yas<=60){
            qiymet = 5;
        }else {
            qiymet = 3;
        }
        System.out.println("Qiymət: " + qiymet);
        System.out.print("\nBilet sayını qeyd edin: ");
        int bilet = sc.nextInt();
        double total = bilet * qiymet;

        System.out.println("Ümumi məbləğ: " + total);


    }
}
