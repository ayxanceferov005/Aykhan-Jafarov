package AbbTech_5ci_HW;

import java.util.Scanner;

public class Tapsiriq_15 {
    public static void main(String[] args){

        // Parol Gücü Yoxlaması - Task 15


        Scanner sc = new Scanner(System.in);
        System.out.println("Parolu daxil edin");
        String parol = sc.nextLine();
        int uzunluq = parol.length();

        // aşağıdaki ilk  qaydada sadəcə parol.length  etsək çoxlu boşluq da
        // parol sayılır, bu səbəbdən trim istifadə etdim

        if(parol.trim().length()==0) {
            System.out.println("Parol boş ola bilməz");
        } else if(uzunluq<6) {
            System.out.println("Zəif");
        } else if (uzunluq>=6 && uzunluq<=9) {
            System.out.println("Orta");
        } else {
            System.out.println("Güclü");
        }


    }
}
