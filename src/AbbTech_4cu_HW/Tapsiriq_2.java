package AbbTech_4cu_HW;

import java.util.Scanner;


public class Tapsiriq_2 {
    public static void main (String[] args){

        // Kredit Hesabı - Task 2


        Scanner sc = new Scanner(System.in);
        System.out.println("Kredit məbləği:");
        double kreditMeblegi = sc.nextDouble();

        System.out.println("İllik faiz: ");
        double illikFaiz = sc.nextDouble();

        System.out.println("Müddət: ");
        double muddet = sc.nextDouble();

        double umumiFaiz = kreditMeblegi * (illikFaiz/100);
        double umumiOdenis = kreditMeblegi + umumiFaiz;
        double ayliqODenis =  umumiOdenis/muddet;

        System.out.println("Ümumi faiz: " + umumiFaiz);
        System.out.println("Ümumi ödəniş: " + umumiOdenis);
        System.out.println("Aylıq ödəniş: " + ayliqODenis);

        }


    }

