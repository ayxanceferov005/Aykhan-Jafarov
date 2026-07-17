package AbbTech_8_ci_HW;

import java.util.Scanner;

public class Tapsiriq_3 {
    public static void main(String[] args) {

        // Müsbət ədəd yoxlaması - Task 3

        Scanner sc = new Scanner(System.in);
        int number;

        do {
            System.out.print("Ədəd daxil edin: ");
            number = sc.nextInt();

            if (number <= 0) { // ədəd mənfi olduqda bu qaydaya əsasən yenidən soruşur
                System.out.println("Yenidən daxil edin:");
            }

        } while (number <= 0); // müsabət ədəd qeyd etdikdə vvhile partlayır və sout işə düşür

        System.out.println("Qəbul edildi: " + number);
    }
}
