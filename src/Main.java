import java.util.Scanner;

/**
 * Kelas Main (Indikator 1)
 * Kelas utama untuk menjalankan aplikasi restoran.
 * Menggunakan berbagai method untuk mengelola alur program.
 */
public class Main {

    // Global scanner untuk input pengguna
    static Scanner scanner = new Scanner(System.in);

    // Array untuk menyimpan daftar menu (Indikator 2)
    // 'static' agar bisa diakses oleh method static lainnya.
    static Menu[] daftarMenu;

    /**
     * Method main: Titik awal eksekusi program.
     */
    public static void main(String[] args) {
        // 1. Siapkan data menu
        inisialisasiMenu();

        // 2. Tampilkan menu ke pelanggan
        tampilkanMenu();

        // 3. Mulai proses pemesanan
        prosesPemesanan();

        // Tutup scanner setelah selesai
        scanner.close();
    }


    public static void inisialisasiMenu() {
        // Inisialisasi array dengan 8 slot
        daftarMenu = new Menu[8];

        // Membuat objek Menu dan memasukkannya ke array (Indikator 1)
        daftarMenu[0] = new Menu("Nasi Goreng", 25000, "Makanan");
        daftarMenu[1] = new Menu("Mie Ayam", 20000, "Makanan");
        daftarMenu[2] = new Menu("Soto Betawi", 30000, "Makanan");
        daftarMenu[3] = new Menu("Nasi Padang", 28000, "Makanan");

        daftarMenu[4] = new Menu("Es Teh Manis", 8000, "Minuman");
        daftarMenu[5] = new Menu("Jus Alpukat", 15000, "Minuman");
        daftarMenu[6] = new Menu("Es Jeruk", 10000, "Minuman");
        daftarMenu[7] = new Menu("Kopi Susu", 18000, "Minuman");
    }

    public static void tampilkanMenu() {
        System.out.println("===== Selamat Datang di Restoran =====");
        System.out.println("Silakan pilih menu kami:");

        System.out.println("\n--- Makanan ---");
        System.out.println("1. " + daftarMenu[0].nama + "\t- Rp" + daftarMenu[0].harga);
        System.out.println("2. " + daftarMenu[1].nama + "\t\t- Rp" + daftarMenu[1].harga);
        System.out.println("3. " + daftarMenu[2].nama + "\t- Rp" + daftarMenu[2].harga);
        System.out.println("4. " + daftarMenu[3].nama + "\t- Rp" + daftarMenu[3].harga);

        System.out.println("\n--- Minuman ---");
        System.out.println("5. " + daftarMenu[4].nama + "\t- Rp" + daftarMenu[4].harga);
        System.out.println("6. " + daftarMenu[5].nama + "\t- Rp" + daftarMenu[5].harga);
        System.out.println("7. " + daftarMenu[6].nama + "\t\t- Rp" + daftarMenu[6].harga);
        System.out.println("8. " + daftarMenu[7].nama + "\t\t- Rp" + daftarMenu[7].harga);
        System.out.println("========================================");
    }

    public static void prosesPemesanan() {
        Menu pesanan1 = null, pesanan2 = null, pesanan3 = null, pesanan4 = null;
        int qty1 = 0, qty2 = 0, qty3 = 0, qty4 = 0;
        double total1 = 0, total2 = 0, total3 = 0, total4 = 0;

        System.out.println("\nSilakan masukkan pesanan Anda (maksimal 4 menu).");

        // --- Pesanan 1 ---
        System.out.print("Masukkan nomor menu pesanan 1 (1-8): ");
        int no1 = scanner.nextInt();
        System.out.print("Masukkan jumlah pesanan 1: ");
        qty1 = scanner.nextInt();
        // Menggunakan method helper dengan switch-case
        pesanan1 = getMenuFromNomor(no1);
        // Struktur Keputusan: if (Indikator 3)
        if (pesanan1 != null) {
            total1 = pesanan1.harga * qty1;
        } else {
            System.out.println("Menu tidak valid.");
            qty1 = 0; // Batalkan pesanan jika tidak valid
        }

        // --- Pesanan 2 ---
        System.out.print("Masukkan nomor menu pesanan 2 (1-8, ketik 0 jika selesai): ");
        int no2 = scanner.nextInt();
        // Struktur Keputusan: if-else (Indikator 3)
        if (no2 > 0) {
            System.out.print("Masukkan jumlah pesanan 2: ");
            qty2 = scanner.nextInt();
            pesanan2 = getMenuFromNomor(no2);
            if (pesanan2 != null) {
                total2 = pesanan2.harga * qty2;
            } else {
                System.out.println("Menu tidak valid.");
                qty2 = 0;
            }
        }

        // --- Pesanan 3 ---
        System.out.print("Masukkan nomor menu pesanan 3 (1-8, ketik 0 jika selesai): ");
        int no3 = scanner.nextInt();
        if (no3 > 0) {
            System.out.print("Masukkan jumlah pesanan 3: ");
            qty3 = scanner.nextInt();
            pesanan3 = getMenuFromNomor(no3);
            if (pesanan3 != null) {
                total3 = pesanan3.harga * qty3;
            } else {
                System.out.println("Menu tidak valid.");
                qty3 = 0;
            }
        }

        // --- Pesanan 4 ---
        System.out.print("Masukkan nomor menu pesanan 4 (1-8, ketik 0 jika selesai): ");
        int no4 = scanner.nextInt();
        if (no4 > 0) {
            System.out.print("Masukkan jumlah pesanan 4: ");
            qty4 = scanner.nextInt();
            pesanan4 = getMenuFromNomor(no4);
            if (pesanan4 != null) {
                total4 = pesanan4.harga * qty4;
            } else {
                System.out.println("Menu tidak valid.");
                qty4 = 0;
            }
        }

        // Hitung SubTotal
        double subTotal = total1 + total2 + total3 + total4;

        // Panggil method cetak struk dengan semua data pesanan
        cetakStruk(pesanan1, qty1, total1, pesanan2, qty2, total2, pesanan3, qty3, total3, pesanan4, qty4, total4, subTotal);
    }

    /**
     * Method helper untuk mendapatkan objek Menu berdasarkan nomor.
     * Menggunakan Struktur Keputusan: switch-case (Indikator 3)
     */
    public static Menu getMenuFromNomor(int nomor) {
        switch (nomor) {
            case 1: return daftarMenu[0];
            case 2: return daftarMenu[1];
            case 3: return daftarMenu[2];
            case 4: return daftarMenu[3];
            case 5: return daftarMenu[4];
            case 6: return daftarMenu[5];
            case 7: return daftarMenu[6];
            case 8: return daftarMenu[7];
            default: return null; // Jika nomor tidak valid
        }
    }

    /**
     * Method untuk menghitung total biaya dan mencetak struk.
     * Menggunakan berbagai struktur keputusan (if, nested if) (Indikator 3)
     */
    public static void cetakStruk(Menu p1, int q1, double t1, Menu p2, int q2, double t2,
                                  Menu p3, int q3, double t3, Menu p4, int q4, double t4, double subTotal) {

        System.out.println("\n\n========= STRUK PEMBAYARAN ==========");

        // Menampilkan item yang dipesan (hanya jika ada)
        if (p1 != null && q1 > 0) {
            System.out.println(p1.nama + "\t" + q1 + " x " + p1.harga + "\t= " + t1);
        }
        if (p2 != null && q2 > 0) {
            System.out.println(p2.nama + "\t" + q2 + " x " + p2.harga + "\t= " + t2);
        }
        if (p3 != null && q3 > 0) {
            System.out.println(p3.nama + "\t" + q3 + " x " + p3.harga + "\t= " + t3);
        }
        if (p4 != null && q4 > 0) {
            System.out.println(p4.nama + "\t" + q4 + " x " + p4.harga + "\t= " + t4);
        }

        System.out.println("--------------------------------------");
        System.out.println("SubTotal: \t\t\t= " + subTotal);

        // --- Perhitungan Biaya Tambahan dan Diskon ---
        double pajak = subTotal * 0.10;
        double biayaLayanan = 20000;
        double diskonPersen = 0;

        // Skenario 1: Diskon 10% jika total > 100.000
        if (subTotal > 100000) {
            diskonPersen = subTotal * 0.10;
        }

        // Skenario 2: Beli 1 Gratis 1 Minuman jika total > 50.000
        // Menggunakan Nested If (Indikator 3)
        if (subTotal > 50000) {
            // Kita cari harga minuman termurah yang dipesan
            double minDrinkPrice = Double.MAX_VALUE;

            // Cek pesanan 1-4, TANPA LOOP
            if (p1 != null && p1.kategori.equals("Minuman")) {
                minDrinkPrice = p1.harga;
            }
            if (p2 != null && p2.kategori.equals("Minuman") && p2.harga < minDrinkPrice) {
                minDrinkPrice = p2.harga;
            }
            if (p3 != null && p3.kategori.equals("Minuman") && p3.harga < minDrinkPrice) {
                minDrinkPrice = p3.harga;
            }
            if (p4 != null && p4.kategori.equals("Minuman") && p4.harga < minDrinkPrice) {
                minDrinkPrice = p4.harga;
            }
        }

        // Hitung Total Akhir
        double grandTotal = subTotal + pajak + biayaLayanan - diskonPersen ;

        // Tampilkan detail biaya
        System.out.println("Pajak 10%: \t\t\t= " + pajak);
        System.out.println("Biaya Layanan: \t\t\t= " + biayaLayanan);

        // Tampilkan diskon HANYA JIKA ADA
        if (diskonPersen > 0) {
            System.out.println("Diskon 10% (Total > 100k): \t= -" + diskonPersen);
        }


        System.out.println("--------------------------------------");
        System.out.println("Total Bayar: \t\t\t= " + grandTotal);
        System.out.println("========= Terima Kasih! ============");
    }
}