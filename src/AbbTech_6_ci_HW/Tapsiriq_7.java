package AbbTech_6_ci_HW;

import java.util.Scanner;

public class Tapsiriq_7 {
    public static void main(String[] args) {

        // Say təxmini oyunu - Task 7

        Scanner sc = new Scanner(System.in);

        int gizli = 42;
        int cehd = 0;
        int eded;

        while (true) {
            System.out.println("Ədədi daxil edin: ");
            eded = sc.nextInt();
            cehd++;

            if (eded > gizli) {
                System.out.println("Böyükdür");
            } else if (eded < gizli) {
                System.out.println("Kiçikdir");
            } else {
                System.out.println("Tapdın!");
                break;
            }
        }

        System.out.println("Cəhd sayı" + cehd);

    }
}
