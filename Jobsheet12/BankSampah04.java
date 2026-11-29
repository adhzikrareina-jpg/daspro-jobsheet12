import java.util.Scanner;
public class BankSampah04 {
    
    static Scanner sc = new Scanner (System.in);
    static double[] inputSetoran (int n){
        double[] setoran = new double[n];
        for (int i = 0; i < n; i ++){
            System.out.println("Berat setoran nasabah ke- " + (i + 1) + "(kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }
    static void tampilSetoran (double[] setoran){
        for (int i = 0; i < setoran.length; i ++){
            System.out.println("Nasabah ke- " + (i + 1) + ":" + setoran[i] + " kg ");
        }
    }
    static double totalSetoran (double[] setoran){
        double total = 0;
        for (int i = 0; i < setoran.length; i ++){
            total += setoran [i];
        }
        return total;
    }
    static double hitungSaldo (double berat, double hargaPerKg){
        return berat * hargaPerKg;
    }
    static int nasabahTerbanyak (double[] setoran){
        int indeks = 0;
        for (int i = 1; i < setoran.length; i ++){
            if (setoran [i] > setoran [indeks]){
                indeks = i;
            }
        }
        return indeks;
    }

    public static void main(String[] args) {
        final double hargaPerKg = 3000;

        System.out.print("Masukkan jumlah nasabah (N): ");
        int n = sc.nextInt();
        System.out.println();
        double[] setoran = inputSetoran(n);
        System.out.println();
        System.out.println("---Berat Setoran Tiap Nasabah---");
        tampilSetoran(setoran);

        System.out.println();
        System.out.println("---Saldo Tiap Nasabah---");
        for (int i = 0; i < setoran.length; i ++){
            double saldo = hitungSaldo(setoran[i], hargaPerKg);
            System.out.println("Nasabah ke- " + (i + 1) + ": Rp" + saldo);
        }
        System.out.println();
        System.out.println("Total berat setoran: " + totalSetoran(setoran) + "kg");
        int terbanyak = nasabahTerbanyak(setoran);
        System.out.println("Setoran terbesar: nasabah ke- " + (terbanyak + 1) + "sebanyak " + setoran [terbanyak] + "kg");
    }
}
