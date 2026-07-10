package AbbTech_6_ci_HW;

import java.util.Scanner;

public class Tapsiriq_1 {
    public static void main (String[] args){

        // Qiymətləndirmə hesabatı - Task 1

        Scanner sc = new Scanner(System.in);
        System.out.println("Balınızı daxil edin: ");
        int bal = sc.nextInt();

        if (bal>=50){  // Balın ümumiyyətlə 50 keçib keçmədiyini yoxlayırıq ki, sonrakilar işə düşsün
            System.out.println("Bal: " + bal);
            if (bal>=90){
                System.out.println("Qiymət: Əla");
            }else if(bal>=70){
                System.out.println("Qiymət: Yaxşı");  //Bu bölmədə Balı hərfi qiymətə çeviririk.
            } else {
                System.out.println("Qiymət: Kafi");
            }
        }else {                                      //50-dən az yazıldıqda else sətri işə düşür.
            System.out.println("Bal: " + bal + "\nQiymət: Qeyri-kafi");
        }
    }
}
