import java.util.Scanner;
public class Pegawai_15 {
    public static int banyak(int jamKerja[]) {
        int banyak = 0;
        for (int j = 0; j < jamKerja.length; j++) {
            if (banyak < jamKerja[j]) {
                banyak = jamKerja[j];
            }
        }
        return banyak;
    }
    public static String tentukanStatus(int total) {
        if (total < 40) {
            return "TIDAK LEMBUR";
        } else {
            return "LEMBUR";
        }
    }
    public static int[] totalHari(int jamKerja[][]) {
        int hari[] = new int[5];
        for (int j = 0; j < 5; j++) {
            for (int i = 0; i < jamKerja.length; i++) {
                hari[j] += jamKerja[i][j];
            }
        }
        return hari;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pegawai;
        System.out.print("Jumlah Pegawai : ");
        pegawai = sc.nextInt();
        int jamKerja[][] = new int[pegawai][5];
        String namaPegawai[] = new String[pegawai];
        for (int i = 0; i < jamKerja.length; i++) {
            int j = 0;
            System.out.print("Masukkan Nama Pegawai : ");
            namaPegawai[i] = sc.next();
            do {
                System.out.print("Masukkan Jam Kerja "
                    + (j + 1) + " : ");
                int jam = sc.nextInt();
                if (jam < 0 || jam > 12) {
                    System.out.println(
                        "Jam tidak valid, Ulangi!");
                } else {
                    jamKerja[i][j] = jam;
                    j++;
                }
            } while (j < 5);
        }
        System.out.println("\n=== HASIL DATA PEGAWAI ===");
        for (int i = 0; i < jamKerja.length; i++) {
            int total = 0;
            for (int j = 0; j < 5; j++) {
                total += jamKerja[i][j];
            }
            int terbanyak = banyak(jamKerja[i]);
            String status = tentukanStatus(total);
            System.out.println(namaPegawai[i]
                + ": total " + total
                + ", terbanyak " + terbanyak
                + ", " + status);
        }
        int hari[] = totalHari(jamKerja);
        System.out.print("\nTotal per hari: ");
        int tertinggi = 0;
        int hariTertinggi = 0;
        for (int j = 0; j < hari.length; j++) {
            System.out.print(hari[j]);
            if (j < hari.length - 1) {
                System.out.print(", ");
            }
            if (hari[j] > tertinggi) {
                tertinggi = hari[j];
                hariTertinggi = j + 1;
            }
        }
        System.out.println("\nHari tertinggi adalah hari "
            + hariTertinggi + " (" + tertinggi + " jam).");
        sc.close();
    }
}