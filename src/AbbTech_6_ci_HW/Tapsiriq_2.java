package AbbTech_6_ci_HW;

import java.util.Scanner;

public class Tapsiriq_2 {
    public static void main (String[] args) {


        // Sinifin orta balı  - Task 2

        Scanner sc = new Scanner(System.in);

        int cem = 0;

        for (int i = 1; i <= 10; i++) {  // 10 telebenin qiymetini loop-la alırıq
            System.out.print(i + "-ci tələbənin balını daxil edin: ");
            cem = cem + sc.nextInt();
        }

        double orta = (double) cem / 10;

        if (orta > 70) {               //if-lə uğurlu-uğursuz şərtini yazırıq.
            System.out.println("Sinif uğurludur");
        } else {
            System.out.println("Əlavə işə ehtiyac var");
        }
    }
    }