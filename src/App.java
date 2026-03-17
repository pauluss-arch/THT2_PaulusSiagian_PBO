import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Inisialisasi Stok dan Harga
        int stokVIP = 5, hargaVIP = 1500000;
        int stokFestival = 25, hargaFestival = 800000;
        int stokTribune = 35, hargaTribune = 500000;

        // Loop Utama Mesin (Selalu menyala)
        while (true) {
            System.out.println("\n=== WELCOME TO UNIVERSITAS PERTAMINA SOUNDFEST 2026 ===");
            System.out.println("Sisa Stok Tiket:");
            System.out.println("1. VIP      (Rp " + hargaVIP + ") - Stok: " + stokVIP);
            System.out.println("2. Festival (Rp " + hargaFestival + ") - Stok: " + stokFestival);
            System.out.println("3. Tribune  (Rp " + hargaTribune + ")  - Stok: " + stokTribune);
            System.out.println("4. Matikan Mesin (Staff Only)");
            System.out.print("Pilih Menu: ");

            int pilihan = input.nextInt();

            // Menu Rahasia untuk Mematikan Mesin
            if (pilihan == 4) {
                System.out.println("Mesin dimatikan. Sampai jumpa!");
                break;
            }

            // Validasi pilihan menu
            if (pilihan < 1 || pilihan > 3) {
                System.out.println("Menu tidak tersedia!");
                continue;
            }

            System.out.print("Masukkan jumlah tiket yang ingin dibeli: ");
            int jumlahBeli = input.nextInt();

            // Menentukan variabel berdasarkan pilihan
            int stokSekarang = 0, hargaTiket = 0, syaratUsia = 0;
            String kategori = "";

            if (pilihan == 1) {
                stokSekarang = stokVIP;
                hargaTiket = hargaVIP;
                syaratUsia = 18;
                kategori = "VIP";
            } else if (pilihan == 2) {
                stokSekarang = stokFestival;
                hargaTiket = hargaFestival;
                syaratUsia = 15;
                kategori = "Festival";
            } else if (pilihan == 3) {
                stokSekarang = stokTribune;
                hargaTiket = hargaTribune;
                syaratUsia = 0; // Tidak ada batasan
                kategori = "Tribune";
            }

            // 1. Validasi Stok
            if (jumlahBeli > stokSekarang) {
                System.out.println("Maaf, stok " + kategori + " tidak mencukupi (Sisa: " + stokSekarang + ").");
                continue;
            }

            // Proses Input Usia
            int tiketBerhasil = 0;
            long totalTagihan = 0;
            boolean batalDarurat = false;

            for (int i = 1; i <= jumlahBeli; i++) {
                int usia;

                // 2. Loop Validasi Usia Logis
                while (true) {
                    System.out.print("Masukkan usia untuk Tiket ke-" + i + " (Ketik -1 untuk Batal): ");
                    usia = input.nextInt();

                    if (usia == -1) {
                        batalDarurat = true;
                        break;
                    }

                    if (usia > 0 && usia < 120) {
                        break; 
                    } else {
                        System.out.println("Usia tidak logis. Silakan masukkan kembali.");
                    }
                }

                if (batalDarurat) {
                    System.out.println("Transaksi dibatalkan secara paksa.");
                    break;
                }

                // 3. Verifikasi Syarat Usia per Kategori
                if (usia >= syaratUsia) {
                    System.out.println(">> Tiket ke-" + i + " Berhasil diverifikasi.");
                    tiketBerhasil++;
                    totalTagihan += hargaTiket;

                    // Update stok asli
                    if (pilihan == 1) stokVIP--;
                    else if (pilihan == 2) stokFestival--;
                    else if (pilihan == 3) stokTribune--;
                } else {
                    System.out.println(">> Tiket ke-" + i + " Gagal: Usia minimal adalah " + syaratUsia + " tahun.");
                }
            }

            // 4. Cetak Nota Akhir
            if (!batalDarurat) {
                System.out.println("\n--- NOTA PEMESANAN ---");
                System.out.println("Kategori       : " + kategori);
                System.out.println("Tiket Berhasil : " + tiketBerhasil);
                System.out.println("Total Tagihan  : Rp " + totalTagihan);
                System.out.println("----------------------");
            }
        }
        input.close();
    }
}