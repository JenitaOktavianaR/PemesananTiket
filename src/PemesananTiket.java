import java.util.Scanner;

public class PemesananTiket {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("=== PEMESANAN TIKET PESAWAT ONLINE ===");
        System.out.print("Nama Penumpang     : ");
        String nama = in.nextLine();

        System.out.print("Kota Asal          : ");
        String asal = in.nextLine();

        System.out.print("Kota Tujuan        : ");
        String tujuan = in.nextLine();

        System.out.println("Pilih Maskapai:");
        System.out.println("1. Garuda Indonesia (Rp1.200.000)");
        System.out.println("2. Lion Air         (Rp800.000)");
        System.out.println("3. Citilink         (Rp950.000)");
        System.out.print("Pilihan (1-3): ");
        int pilihan = in.nextInt();

        double harga = 0;
        String maskapai = "";

        switch (pilihan) {
            case 1 -> { maskapai = "Garuda Indonesia"; harga = 1200000; }
            case 2 -> { maskapai = "Lion Air"; harga = 800000; }
            case 3 -> { maskapai = "Citilink"; harga = 950000; }
            default -> System.out.println("Pilihan tidak valid!");
        }

        System.out.println("\nPilih Kelas:");
        System.out.println("1. Ekonomi");
        System.out.println("2. Bisnis (+50%)");
        System.out.print("Pilihan (1/2): ");
        int kelas = in.nextInt();

        if (kelas == 2) {
            harga *= 1.5;
        }

        System.out.println("\n=== RINCIAN PEMESANAN ===");
        System.out.println("Nama       : " + nama);
        System.out.println("Dari       : " + asal);
        System.out.println("Tujuan     : " + tujuan);
        System.out.println("Maskapai   : " + maskapai);
        System.out.println("Kelas      : " + (kelas == 1 ? "Ekonomi" : "Bisnis"));
        System.out.println("Total Bayar: Rp" + String.format("%,.0f", harga));
        System.out.println("\nTerima kasih telah memesan tiket dengan kami!");
        in.close();
    }
}