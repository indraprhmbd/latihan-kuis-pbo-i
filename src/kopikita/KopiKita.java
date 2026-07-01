package kopikita;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Program utama KopiKita
 * Sistem kasir sederhana untuk kedai kopi
 */
public class KopiKita {

    private static ArrayList<Pelanggan> daftarPelanggan = new ArrayList<>();
    private static ArrayList<PesananKopi> daftarPesanan = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            tampilkanMenu();
            System.out.print("Pilih menu (1-3): ");
            String pilihan = scanner.nextLine();

            switch (pilihan) {
                case "1":
                    buatPesananBaru();
                    break;
                case "2":
                    tampilkanRekap();
                    break;
                case "3":
                    running = false;
                    System.out.println("Terima kasih telah berkunjung ke KopiKita!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.\n");
            }
        }
    }

    private static void tampilkanMenu() {
        System.out.println("\n===== KOPIKITA =====");
        System.out.println("1. Buat Pesanan Baru");
        System.out.println("2. Tampilkan Rekap Pesanan");
        System.out.println("3. Keluar");
        System.out.println("====================");
    }

    private static void buatPesananBaru() {
        try {
            // Input nama pelanggan
            System.out.print("Nama Pelanggan: ");
            String nama = scanner.nextLine();

            // Input nomor meja dengan validasi
            System.out.print("Nomor Meja: ");
            String nomorMeja = scanner.nextLine();

            // Validasi nomor meja (harus angka saja)
            if (!nomorMeja.matches("\\d+")) {
                System.out.println("Error: Nomor meja harus berisi angka saja. Pesanan dibatalkan.\n");
                return;
            }

            // Input harga dasar
            System.out.print("Harga Dasar: ");
            double hargaDasar;
            try {
                hargaDasar = Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: Harga dasar harus berupa angka. Pesanan dibatalkan.\n");
                return;
            }

            // Input jenis kopi
            System.out.println("Jenis Kopi:");
            System.out.println("1. Kopi Regular");
            System.out.println("2. Kopi Spesial");
            System.out.print("Pilih (1/2): ");
            String jenisKopi = scanner.nextLine();

            // Buat pesanan berdasarkan jenis
            PesananKopi pesanan;
            if ("1".equals(jenisKopi)) {
                pesanan = new KopiRegular(hargaDasar);
            } else if ("2".equals(jenisKopi)) {
                pesanan = new KopiSpesial(hargaDasar);
            } else {
                System.out.println("Error: Jenis kopi tidak valid. Pesanan dibatalkan.\n");
                return;
            }

            // Buat pelanggan dan simpan
            Pelanggan pelanggan = new Pelanggan(nama, nomorMeja);
            daftarPelanggan.add(pelanggan);
            daftarPesanan.add(pesanan);

            System.out.println("Pesanan berhasil dibuat!\n");

        } catch (DataPesananTidakValidException e) {
            System.out.println("Error: " + e.getMessage() + ". Pesanan dibatalkan.\n");
        }
    }

    private static void tampilkanRekap() {
        if (daftarPesanan.isEmpty()) {
            System.out.println("Belum ada pesanan.\n");
            return;
        }

        System.out.println("\n===== REKAP PESANAN KOPİKITA =====");
        for (int i = 0; i < daftarPesanan.size(); i++) {
            Pelanggan p = daftarPelanggan.get(i);
            PesananKopi pesanan = daftarPesanan.get(i);

            System.out.println("\nPesanan #" + (i + 1));
            System.out.println("ID Pelanggan: " + p.getIdPelanggan());
            System.out.println("Nama Pelanggan: " + p.getNama());
            System.out.println("Nomor Meja: " + p.getNomorMeja());
            System.out.println("Nama Kopi: " + pesanan.getNamaKopi());
            System.out.println("Total Harga: Rp " + (int) pesanan.hitungTotalHarga());

            // Tampilkan info refill jika KopiSpesial
            if (pesanan instanceof Refill) {
                ((Refill) pesanan).cetakInfoRefill();
            }
        }
        System.out.println("\n=====================================\n");
    }
}
