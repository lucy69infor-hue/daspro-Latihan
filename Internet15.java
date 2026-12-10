import java.util.Scanner;

public class Internet15 {
    public static double hitungRataRata (double [] hasilUji,int jumlahGagal) {
        double total = 0;
        int jumlahBerhasil = hasilUji.length - jumlahGagal;
        for (double nilai : hasilUji) {
            total += nilai;
        }
        if (jumlahBerhasil == 0) {
            return 0;
        }
        return total / jumlahBerhasil;
    }
    public static String tentukanStatus (double ratarata) {
        if (ratarata < 20) {
            return "TIDAK LAYAK";
        } else {
            return "LAYAK";
        }
        
    }
    public static void main (String []args) {
        Scanner sc = new Scanner(System.in);
        double hasilUji [] = new double [5];
        int jumlahGagal = 0;
        for (int i = 0; i < hasilUji.length; i++) {
            System.out.print("Uji ke-" + (i + 1) + " (Mbps): ");
            hasilUji[i] = sc.nextDouble();
            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }
        double ratarata = hitungRataRata(hasilUji, jumlahGagal);
        String Status = tentukanStatus(ratarata);

        System.out.println("Uji Gagal : " + jumlahGagal);
        System.out.println("Rata-rata Hasil uji : " + ratarata);
        System.out.println("Status Internet : " + Status);
        sc.close();
    }
}