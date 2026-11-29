package Jobsheet12;

import java.util.Scanner;

public class HitungBalok04 {

    static int hitungLuas(int pjg, int lb) {
        int luas = pjg * lb;
        return luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        for (int i = 1; i <= 3; i++) {
            System.out.println("\n--- Balok ke-" + i + " ---");
            System.out.println("Masukkan panjang");
            int p = input.nextInt();
            System.out.println("Masukkan lebar");
            int l = input.nextInt();
            System.out.println("Masukkan tinggi");
            int t = input.nextInt();

            System.out.println("Luas Persegi Panjang adalah " + hitungLuas(p, l));
            System.out.println("Volume Balok adalah " + hitungVolume(t, p, l));
            System.out.println("Luas Permukaan Balok adalah " + hitungLuasPermukaanBalok(p, l, t));
        }
        input.close();
    }
}