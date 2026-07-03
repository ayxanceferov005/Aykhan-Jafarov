package AbbTech_4cu_HW;

import java.util.Scanner;

public class Tapsiriq_1 {
    public static void main (String[] args) {

        // Dörd Əməliyyat + Qalıq    -   Task 1

        Scanner sc = new Scanner(System.in);

        System.out.println("a ədədini daxil et: ");
        int a = sc.nextInt();
        System.out.println("b ədədini daxil et: ");
        int b = sc.nextInt();


        int cem =a+b;
        int vurma = a*b;
        int bolme = a/b;
        int cixma = a-b;
        int qaliq = a%b;

        System.out.println("Cəmi: " + cem);
        System.out.println("Vurma: " + vurma);
        System.out.println("Bölmə: " + bolme);
        System.out.println("Çıxma: " + cixma);
        System.out.println("Qalıq: " + qaliq);

        /* Bölmə əməliyyatında a dəyəri b dəyərindən kiçik olarsa cavab 0 olaraq əks olunacaq.
        Və ya kəsrli cavab alınması əvəzində tam cavab təqdim olunur
        Buna səbəb dəyərlərin İNT-lə təqdim olunmasıdır. */



    }
}
