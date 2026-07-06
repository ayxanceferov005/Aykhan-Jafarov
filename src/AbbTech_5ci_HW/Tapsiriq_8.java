package AbbTech_5ci_HW;

import java.util.Scanner;

public class Tapsiriq_8 {
    public static void main(String[] args) {

        // Üçbucaq Növü - Task 8


        Scanner sc = new Scanner(System.in);
        System.out.println("Üçbucağın 3 tərəf uzunluqların qeyd edin");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        if (a >= b + c || b >= a + c || c >= a + b) {
            System.out.println("Belə üçbucaq mövcud deyil");
        } else if (a == b && a == c && b == c) {
            System.out.println("Bərabərtərəfli");
        } else if ((a == b && a != c) || (a == c && a != b) || (b == c && b != a)) {
            System.out.println("Bərabəryanlı");
        } else {
            System.out.println("Müxtəliftərəfli");
        }
    }
}





