package AbbTech_4cu_HW;

import java.util.Scanner;

public class Tapsiriq_5 {
    public static void main (String[] args){

        // Widening vs Narrowing - Task 5


        Scanner sc = new Scanner(System.in);
        System.out.println("Tam ədəd daxil edin: ");
        int tamEded = sc.nextInt();
        double doubleTamEded = tamEded;
        System.out.println("Widening double-a: " + doubleTamEded);

        System.out.println("\nKəsr ədəd daxil edin: ");
        double kesrliEded = sc.nextDouble();
        int intKesrliEded = (int)kesrliEded;
        System.out.println("Narrowing int-ə: " + intKesrliEded);

        /*Narrowing əmməliyyatında manual olaraq sistemə kəsr hissəsini silməsini istəyirik,
        bu səbəbdən cavab tam olaraq əks olunur*/

    }

}
