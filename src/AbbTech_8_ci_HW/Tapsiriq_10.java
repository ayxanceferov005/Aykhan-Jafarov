package AbbTech_8_ci_HW;

public class Tapsiriq_10 {
    public static void main(String[] args) {

        // Min və indeksi - Task 10

        int[] ballar = {45, 78, 92, 30, 65, 88};

        int enKicik = ballar[0];
        int indeks = 0;

        for (int i = 1; i < ballar.length; i++) { // ən kiçik [0] olduğu üçün 1-dən başlayır
            if (ballar[i] < enKicik) {
                enKicik = ballar[i]; //növbəti kiçik balı tapdıqda bərabər edir dəyişəni
                indeks = i;
            }
        }

        System.out.println("Ən kiçik bal: " + enKicik);
        System.out.println("İndeks: " + indeks);
    }

}
