package AbbTech_6_ci_HW;

import java.util.Scanner;

public class Tapsiriq_5 {
    public static void main(String[] args) {


       // Faiz artımı - Task 5


        Scanner sc = new Scanner(System.in);

        System.out.print("İlkin əmanəti daxil edin: ");
        double ilkinEmanet = sc.nextDouble();

        System.out.print("İllik faizi daxil edin: ");
        double faiz = sc.nextDouble();

        double mebleg = ilkinEmanet;
        double hedef = ilkinEmanet * 2;
        int il = 0;

        while (mebleg < hedef) {

            mebleg = mebleg + mebleg * faiz / 100;
            il++;

            System.out.println(il + "-ci ilin sonunda məbləğ: " + mebleg);
        }

        System.out.println("İkiqat olmaq üçün lazım olan il sayı: " + il);
    }
}
