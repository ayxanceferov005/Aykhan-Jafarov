package AbbTech_8_ci_HW;

import java.util.Scanner;

public class Tapsiriq_4 {
    public static void main(String[] args) {

        // 0-a qədər cəmlə - Task 4

        Scanner sc = new Scanner(System.in);

        int number;
        int sum = 0;

        do {
            System.out.print("Ədəd daxil edin: ");
            number = sc.nextInt();

            if (number != 0) { // ədəd sıfır olmadığı müddətcə cəmləyir
                sum += number;
            }

        } while (number != 0); // sıfır olduqda aşağıdaki sout əks olunur

        System.out.println("Cəm: " + sum);
    }
}
