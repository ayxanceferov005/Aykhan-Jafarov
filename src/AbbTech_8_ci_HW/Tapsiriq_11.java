package AbbTech_8_ci_HW;

public class Tapsiriq_11 {
    public static void main(String[] args) {

        // Əsl kopya - Task 11

        int[] orijinal = {5, 10, 15, 20};

        int[] kopya = new int[orijinal.length]; // kopa nevv int-le yaradılır

        for (int i = 0; i < orijinal.length; i++) {
            kopya[i] = orijinal[i]; // daha sonra içinin eyni olması qeyd olunur
        }

        kopya[0] = 99; // kopyadakı ilk ədədə yeni dəyər veririk

        System.out.print("Orijinal: ");
        for (int eded : orijinal) { // orjinal icinden getirir
            System.out.print(eded + " ");
        }

        System.out.println();

        System.out.print("Kopya: ");
        for (int eded : kopya) { // kopya içinden getirir
            System.out.print(eded + " ");
        }
    }
}
