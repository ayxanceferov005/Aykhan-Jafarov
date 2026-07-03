package AbbTech_4cu_HW;

import java.util.Scanner;
import java.util.SortedMap;

public class Tapsiriq_3 {
    public static void main (String[] args){

        // 3 Rəqəmli Ədədi Parçala - Task 3

        Scanner sc = new Scanner(System.in);
        System.out.println("3 rəqəmli tam ədəd daxil edin: ");

        int eded =  sc.nextInt();

        int yuzler = eded/100;
        int onlar = (eded%100)/10;
        int birler = eded%10;

        System.out.println("Yüzlər: " + yuzler);
        System.out.println("Onlar: " + onlar);
        System.out.println("Birlər: " + birler);


    }

}
