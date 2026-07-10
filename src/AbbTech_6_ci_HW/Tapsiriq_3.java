package AbbTech_6_ci_HW;

import java.util.Scanner;

 public class Tapsiriq_3 {
    public static void main (String[] args){

        // Kassa qalığı - Task 3


        Scanner sc = new Scanner(System.in);
        System.out.print("İlkin balansı daxil et: ");
        double ilkinBalans = sc.nextDouble();



        while (true){
            System.out.println("\nƏməliyyat məbləğini daxil edin: ");
            double emeliyyat = sc.nextDouble();

            if (emeliyyat == 0){   // 0 yazıldıqda əməliyyatın dayandırılması üçün qeyd olunur.
                System.out.println("Dayandırıldı.");
                break;
            }
            ilkinBalans = ilkinBalans + emeliyyat;
            System.out.print("Əməliyyatdan sonraki balans: " + ilkinBalans);
            if (ilkinBalans<0){
                System.out.println("\nBalans mənfidir"); // Balans 0-dan aşağı olsa bildiriş
                   }

        }


        }

    }

